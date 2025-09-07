/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package hotel;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.Date;
import java.awt.Toolkit;
import java.sql.SQLException; // Se recomienda importar SQLException explícitamente
import java.sql.Types;      // <-- CORRECCIÓN 2: IMPORTACIÓN AÑADIDA PARA RESOLVER EL ERROR "CANNOT FIND SYMBOL"

/**
 *
 * @author BRYAN
 */
public class RegistrarReserva extends javax.swing.JDialog {

    /**
     * Creates new form RegistrarReserva
     */
    public RegistrarReserva(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        llenarProximoID(); // Llenar automáticamente el ID al abrir la ventana
    }

    private void llenarProximoID() {
        String sql = "SELECT ISNULL(MAX(id_reserva), 0) + 1 AS proximo_id FROM ReservaHabitacion";

        try (Connection conn = conectarBD();
                java.sql.Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                caja1.setText(String.valueOf(rs.getInt("proximo_id")));
                caja1.setEditable(false);
            }
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener el próximo ID: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Connection conectarBD() throws java.sql.SQLException {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Hotel;user=sa;password=123456789;encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url);
    }

    // <-- CORRECCIÓN 1: SE AJUSTÓ LA FIRMA DEL MÉTODO Y EL TIPO DE DATO DEL PARÁMETRO
    private boolean registrarReserva(Date fechaEntrada, Date fechaSalida,
            int idHabitacion, int idServicio,
            int idCliente, int idEmpleado, // Se cambió de String dniCliente a int idCliente
            int cantidadPersonas, String metodoPago,
            String comentarios, String estado) throws java.sql.SQLException {
        try (Connection conn = conectarBD()) {
            String sql = "{call proced6(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

            try (CallableStatement stmt = conn.prepareCall(sql)) {
                stmt.setDate(1, new java.sql.Date(fechaEntrada.getTime()));
                stmt.setDate(2, new java.sql.Date(fechaSalida.getTime()));
                stmt.setInt(3, idHabitacion);
                stmt.setInt(4, idServicio);
                stmt.setInt(5, idCliente); // Se cambió de setString a setInt para usar el ID numérico
                stmt.setInt(6, idEmpleado);
                stmt.setInt(7, cantidadPersonas);
                stmt.setString(8, metodoPago);
                stmt.setString(9, comentarios);
                stmt.setString(10, estado);

                int filasAfectadas = stmt.executeUpdate();
                return filasAfectadas > 0;
            }
        }
    }

    public Integer obtenerIdPorDni(String dni) throws java.sql.SQLException {
        // Usamos tu método conectarBD() para obtener la conexión
        try (Connection conn = conectarBD()) {

            // Sintaxis para llamar al procedimiento almacenado con 1 parámetro de entrada y 1 de salida
            // Asegúrate que el nombre del procedure sea el correcto en tu BD
            String sql = "{call sp_ObtenerIdPorDNI(?, ?)}";

            try (CallableStatement stmt = conn.prepareCall(sql)) {

                // 1. Establecer el parámetro de ENTRADA (el DNI que buscamos)
                stmt.setString(1, dni);

                // 2. Registrar el parámetro de SALIDA (el ID que el procedimiento nos devolverá)
                stmt.registerOutParameter(2, Types.INTEGER); // Esto ya no dará error gracias al import

                // 3. Ejecutar la llamada al procedimiento
                stmt.execute();

                // 4. Obtener el valor del parámetro de salida (el ID_Cliente)
                int idCliente = stmt.getInt(2);

                // 5. Comprobar si el valor obtenido era un SQL NULL.
                if (stmt.wasNull()) {
                    return null; // Significa que no se encontró el DNI.
                }

                // Si se encontró, devolvemos el ID.
                return idCliente;
            }
        }
    }

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {
        // 1. Validar que todos los campos del formulario estén correctos. Esto no cambia.
        if (!validarCampos()) {
            return; // Si no son válidos, no continuamos.
        }

        try {
            // 2. Obtener el DNI ingresado en la caja de texto del formulario.
            String dniCliente = caja2.getText().trim();

            // 3. ¡AQUÍ LA INTEGRACIÓN!
            // Usamos la función que creamos para obtener el ID real del cliente a partir del DNI.
            Integer idCliente = obtenerIdPorDni(dniCliente);

            // 4. Validar si el cliente fue encontrado. ¡Este paso es CRUCIAL!
            if (idCliente == null) {
                // Si el ID es null, significa que el DNI no existe en la tabla de clientes.
                // Mostramos un error claro y detenemos el proceso.
                JOptionPane.showMessageDialog(this,
                        "El DNI '" + dniCliente + "' no pertenece a ningún cliente registrado.\nPor favor, registre al cliente primero.",
                        "Cliente no Encontrado",
                        JOptionPane.ERROR_MESSAGE);
                return; // Detenemos el registro de la reserva.
            }

            // 5. Si el cliente fue encontrado (idCliente no es null), continuamos obteniendo los demás datos.
            Date fechaEntrada = caja3.getDate();
            Date fechaSalida = caja4.getDate();
            int idHabitacion = Integer.parseInt(caja5.getText().trim());
            int idServicio = Integer.parseInt(caja6.getText().trim());
            int idEmpleado = Integer.parseInt(caja8.getText().trim());
            int cantidadPersonas = Integer.parseInt(caja7.getText().trim());
            String metodoPago = obtenerMetodoPago();
            String estado = jComboBox1.getSelectedItem().toString();
            String comentarios = jTextArea1.getText().trim();

            // 6. Llamar al procedimiento almacenado de registro con el ID_Cliente CORRECTO (el número entero).
            // Esta línea ya no dará error de compilación.
            boolean exito = registrarReserva(
                    fechaEntrada, fechaSalida,
                    idHabitacion, idServicio,
                    idCliente, // <-- ¡Aquí pasamos el ID numérico que obtuvimos!
                    idEmpleado,
                    cantidadPersonas, metodoPago,
                    comentarios, estado
            );

            // 7. Mostrar el resultado al usuario. Esto no cambia.
            if (exito) {
                JOptionPane.showMessageDialog(this,
                        "Reserva registrada exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                llenarProximoID();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error: No se pudo registrar la reserva",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLException ex) {
            // Captura errores específicos de SQL (ej. problema de conexión o con el procedure)
            JOptionPane.showMessageDialog(this,
                    "Error de Base de Datos: " + ex.getMessage(),
                    "Error SQL", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            // Captura cualquier otro error inesperado.
            JOptionPane.showMessageDialog(this,
                    "Ocurrió un error inesperado: " + ex.getMessage(),
                    "Error General", JOptionPane.ERROR_MESSAGE);
        }
    }


    // El resto de tu código (validarCampos, limpiarCampos, GUI, etc.) permanece igual.
    // ... pego el resto de tu código para que sea completo ...

    private boolean validarCampos() {
        // Validar campos vacíos
        if (caja2.getText().trim().isEmpty()
                || caja3.getDate() == null
                || caja4.getDate() == null
                || caja5.getText().trim().isEmpty()
                || caja6.getText().trim().isEmpty()
                || caja7.getText().trim().isEmpty()
                || caja8.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validar formato numérico en campos requeridos
        try {
            Integer.parseInt(caja5.getText().trim());
            Integer.parseInt(caja6.getText().trim());
            Integer.parseInt(caja7.getText().trim());
            Integer.parseInt(caja8.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los campos de ID deben ser números enteros",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validar fechas
        if (caja4.getDate().before(caja3.getDate())) {
            JOptionPane.showMessageDialog(this,
                    "La fecha de salida debe ser posterior a la de entrada",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validar método de pago seleccionado
        if (obtenerMetodoPago().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un método de pago",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private String obtenerMetodoPago() {
        if (rdbtn_efectivo.isSelected()) {
            return "EFECTIVO";
        }
        if (rdbtn_yape.isSelected()) {
            return "YAPE";
        }
        if (rdbtn_tarjeta.isSelected()) {
            return "TARJETA DEBITOCREDITO";
        }
        return "";
    }

    // Método para limpiar los campos después de guardar
    private void limpiarCampos() {
        // Limpiar todos los campos excepto el ID
        caja2.setText("");
        caja3.setDate(null);
        caja4.setDate(null);
        caja5.setText("");
        caja6.setText("");
        caja7.setText("");
        caja8.setText("");
        rdbtn_efectivo.setSelected(true);
        jComboBox1.setSelectedIndex(0);
        jTextArea1.setText("");
        caja2.requestFocus();
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        caja2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        caja1 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        caja3 = new com.toedter.calendar.JDateChooser();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        caja8 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        rdbtn_tarjeta = new javax.swing.JRadioButton();
        rdbtn_efectivo = new javax.swing.JRadioButton();
        rdbtn_yape = new javax.swing.JRadioButton();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        caja5 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        caja6 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        caja7 = new javax.swing.JTextField();
        jButton10 = new javax.swing.JButton();
        caja4 = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(153, 153, 0));
        jLabel1.setFont(new java.awt.Font("Castellar", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("registrar reserva");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(190, 30, 570, 50);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/logo1.jpg"))); // NOI18N
        jPanel2.add(jLabel5);
        jLabel5.setBounds(830, 0, 225, 124);

        jPanel3.setLayout(null);

        jLabel2.setText("N° DE RESERVA:");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(20, 30, 150, 30);

        caja2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja2ActionPerformed(evt);
            }
        });
        caja2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja2KeyTyped(evt);
            }
        });
        jPanel3.add(caja2);
        caja2.setBounds(170, 90, 190, 40);

        jLabel7.setText("DNI DEL CLIENTE:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(20, 100, 150, 30);

        jLabel8.setText("FECHA DE SALIDA:");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(530, 100, 150, 30);

        caja1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja1ActionPerformed(evt);
            }
        });
        caja1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja1KeyTyped(evt);
            }
        });
        jPanel3.add(caja1);
        caja1.setBounds(170, 30, 190, 40);

        jLabel11.setText("FECHA DE ENTRADA:");
        jPanel3.add(jLabel11);
        jLabel11.setBounds(530, 30, 150, 30);
        jPanel3.add(caja3);
        caja3.setBounds(660, 20, 150, 40);

        jPanel4.setLayout(null);

        jLabel4.setText("METODO DE PAGO:");
        jPanel4.add(jLabel4);
        jLabel4.setBounds(40, 140, 130, 30);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Confirmada", "Cancelada", "En curso", "Finalizada" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel4.add(jComboBox1);
        jComboBox1.setBounds(670, 40, 140, 30);

        jLabel12.setText("ESTADO:");
        jPanel4.add(jLabel12);
        jLabel12.setBounds(580, 40, 90, 20);

        caja8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja8ActionPerformed(evt);
            }
        });
        caja8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja8KeyTyped(evt);
            }
        });
        jPanel4.add(caja8);
        caja8.setBounds(170, 30, 190, 40);

        jLabel13.setText("COMENTARIOS:");
        jPanel4.add(jLabel13);
        jLabel13.setBounds(540, 120, 120, 30);

        buttonGroup1.add(rdbtn_tarjeta);
        rdbtn_tarjeta.setText("TARJETA DEBITO/CREDITO");
        rdbtn_tarjeta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbtn_tarjetaActionPerformed(evt);
            }
        });
        jPanel4.add(rdbtn_tarjeta);
        rdbtn_tarjeta.setBounds(170, 180, 200, 21);

        buttonGroup1.add(rdbtn_efectivo);
        rdbtn_efectivo.setText("EFECTIVO");
        rdbtn_efectivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbtn_efectivoActionPerformed(evt);
            }
        });
        jPanel4.add(rdbtn_efectivo);
        rdbtn_efectivo.setBounds(170, 120, 160, 21);

        buttonGroup1.add(rdbtn_yape);
        rdbtn_yape.setText("YAPE/PLIN");
        rdbtn_yape.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbtn_yapeActionPerformed(evt);
            }
        });
        jPanel4.add(rdbtn_yape);
        rdbtn_yape.setBounds(170, 150, 160, 21);

        jLabel14.setText("ID DEL EMPLEADO:");
        jPanel4.add(jLabel14);
        jLabel14.setBounds(40, 30, 120, 30);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel4.add(jScrollPane1);
        jScrollPane1.setBounds(670, 120, 234, 86);

        jPanel5.setLayout(null);

        jLabel6.setText("N° DE HABITACION:");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(30, 10, 150, 30);

        caja5.setText("                         ");
        caja5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja5ActionPerformed(evt);
            }
        });
        caja5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja5KeyTyped(evt);
            }
        });
        jPanel5.add(caja5);
        caja5.setBounds(170, 10, 130, 40);

        jLabel9.setText("ID SERVICIO:");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(320, 10, 150, 30);

        caja6.setText("                              ");
        caja6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja6ActionPerformed(evt);
            }
        });
        caja6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja6KeyTyped(evt);
            }
        });
        jPanel5.add(caja6);
        caja6.setBounds(430, 10, 120, 40);

        jLabel10.setText("CANTIDAD DE PERSONAS:");
        jPanel5.add(jLabel10);
        jLabel10.setBounds(580, 10, 150, 30);

        caja7.setText("             ");
        caja7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caja7ActionPerformed(evt);
            }
        });
        caja7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                caja7KeyTyped(evt);
            }
        });
        jPanel5.add(caja7);
        caja7.setBounds(740, 10, 100, 40);

        jButton10.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jButton10.setText("REGISTRAR");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jButton10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jButton10KeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1000, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(415, 415, 415)
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(caja4, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(163, 163, 163))))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(30, 30, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 20, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(129, 129, 129)
                .addComponent(caja4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(88, 88, 88)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 292, Short.MAX_VALUE)
                .addComponent(jButton10)
                .addGap(20, 20, 20))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(0, 158, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(85, 85, 85)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 53, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>                        

    private void caja2ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void caja1ActionPerformed(java.awt.event.ActionEvent evt) {                                      

    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RegistrarReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegistrarReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegistrarReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegistrarReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                RegistrarReserva dialog = new RegistrarReserva(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {                                           
        // TODO add your handling code here:
    }                                          

    private void caja8ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void rdbtn_tarjetaActionPerformed(java.awt.event.ActionEvent evt) {                                              
        // TODO add your handling code here:
    }                                             

    private void rdbtn_efectivoActionPerformed(java.awt.event.ActionEvent evt) {                                               
        // TODO add your handling code here:
    }                                              

    private void rdbtn_yapeActionPerformed(java.awt.event.ActionEvent evt) {                                           
        // TODO add your handling code here:
    }                                          

    private void caja5ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void caja6ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void caja7ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void caja2KeyTyped(java.awt.event.KeyEvent evt) {                               
        char c = evt.getKeyChar();
        if (c < '0' || c > '9')
            evt.consume();
    }                                

    private void caja5KeyTyped(java.awt.event.KeyEvent evt) {                               
        char c = evt.getKeyChar();
        if (c < '0' || c > '9')
            evt.consume();        // TODO add your handling code here:
    }                                

    private void caja7KeyTyped(java.awt.event.KeyEvent evt) {                               
        char c = evt.getKeyChar();
        if (c < '0' || c > '9')
            evt.consume();        // TODO add your handling code here:
    }                                

    private void caja6KeyTyped(java.awt.event.KeyEvent evt) {                               
        char c = evt.getKeyChar();
        if (c < '0' || c > '9')
            evt.consume();        // TODO add your handling code here:
    }                                

    private void caja8KeyTyped(java.awt.event.KeyEvent evt) {                               
        char c = evt.getKeyChar();
        if (c < '0' || c > '9')
            evt.consume();        // TODO add your handling code here:
    }                                

    private void caja1KeyTyped(java.awt.event.KeyEvent evt) {                               

    }                                

    private void jButton10KeyTyped(java.awt.event.KeyEvent evt) {                                   

    }                                  


    // Variables declaration - do not modify                     
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JTextField caja1;
    private javax.swing.JTextField caja2;
    private com.toedter.calendar.JDateChooser caja3;
    private com.toedter.calendar.JDateChooser caja4;
    private javax.swing.JTextField caja5;
    private javax.swing.JTextField caja6;
    private javax.swing.JTextField caja7;
    private javax.swing.JTextField caja8;
    private javax.swing.JButton jButton10;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JRadioButton rdbtn_efectivo;
    private javax.swing.JRadioButton rdbtn_tarjeta;
    private javax.swing.JRadioButton rdbtn_yape;
    // End of variables declaration                   
}