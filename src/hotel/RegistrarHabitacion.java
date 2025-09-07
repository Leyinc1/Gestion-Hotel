/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */

package hotel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import javax.swing.text.*;
import java.awt.Toolkit;

/**
 *
 * @author BRYAN
 */
public class RegistrarHabitacion extends javax.swing.JDialog {
    private Connection conexion;
    /**
     * Creates new form RegistrarHabitacion
     */
    
    private void configurarValidacionNumero() {
    numhab_field.setDocument(new PlainDocument() {
            @Override
            public void insertString(int offs, String str, AttributeSet a) 
                throws BadLocationException {
                if (str == null) return;

                // Solo permite dígitos y longitud máxima de 4 caracteres
                if (str.matches("\\d+") && (getLength() + str.length()) <= 6) {
                    super.insertString(offs, str, a);
                } else {
                    Toolkit.getDefaultToolkit().beep(); // Sonido de error
                }
            }
        });
    }

    private void configurarValidacionPrecio() {
        Precio_Field.setDocument(new PlainDocument() {
            @Override
            public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
                if (str == null) return;

                String currentText = getText(0, getLength());
                String newText = currentText.substring(0, offs) + str + currentText.substring(offs);

                // Validar formato decimal (ej: 100, 100.5, 100.00)
                if (newText.matches("^\\d*\\.?\\d{0,2}$")) {
                    super.insertString(offs, str, a);
                } else {
                    Toolkit.getDefaultToolkit().beep(); // Sonido de error
                }
            }
        });
    }
    public RegistrarHabitacion(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        
        configurarValidacionNumero();
        configurarValidacionPrecio();
    
        llenarProximoID();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        numhab_field = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Precio_Field = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        idhab_Field = new javax.swing.JTextField();
        Pisohab_field = new javax.swing.JComboBox<>();
        Estado_field = new javax.swing.JComboBox<>();
        TipoHab_Field = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("ID HABITACION           :");

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("NUMERO                      :");

        numhab_field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                numhab_fieldActionPerformed(evt);
            }
        });

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("PISO                             :");

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("TIPO DE HABITACION  :");

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("PRECIO                        :");

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("ESTADO                      :");

        jButton1.setText("REGISTRAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jButton1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jButton1KeyTyped(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jLabel7.setBackground(new java.awt.Color(102, 102, 0));
        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("REGISTRAR HABITACION");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel7)
                .addContainerGap(53, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        idhab_Field.setEditable(false);
        idhab_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idhab_FieldActionPerformed(evt);
            }
        });
        idhab_Field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                idhab_FieldKeyTyped(evt);
            }
        });

        Pisohab_field.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10" }));
        Pisohab_field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Pisohab_fieldActionPerformed(evt);
            }
        });

        Estado_field.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Desocupado", "Ocupado", "Mantenimiento" }));
        Estado_field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Estado_fieldActionPerformed(evt);
            }
        });

        TipoHab_Field.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Individual", "Doble", "Suite", "Familiar" }));
        TipoHab_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TipoHab_FieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(Pisohab_field, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(idhab_Field, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TipoHab_Field, 0, 105, Short.MAX_VALUE))
                    .addComponent(numhab_field, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Precio_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                            .addComponent(Estado_field, 0, 1, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(idhab_Field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(Pisohab_field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(numhab_field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(TipoHab_Field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Precio_Field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(Estado_field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
//=================================================================================================
    
    private void llenarProximoID() {
    String sql = "{call sp_ObtenerSiguienteIdHabitacion}";

        try (Connection conn = conectarBD();
         CallableStatement stmt = conn.prepareCall(sql);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            int siguienteId = rs.getInt("SiguienteId");
            idhab_Field.setText(String.valueOf(siguienteId));
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al obtener el próximo ID: " + e.getMessage());
    }
}



    
    // Método para establecer la conexión a la base de datos
private Connection conectarBD() throws SQLException {
    String url = "jdbc:sqlserver://localhost:1433;databaseName=Hotel;user=sa;password=123456789;encrypt=true;trustServerCertificate=true";
    String user = "sa";
    String password = "123456789";
    return DriverManager.getConnection(url, user, password);
}

// Método para registrar la habitación
private Number registrarHabitacion(String numero, int piso, String tipo, double precio, String estado) throws SQLException {
    try (Connection conn = conectarBD()) {
        String sql = "{ ? = call proced3(?, ?, ?, ?, ?) }";
        
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.registerOutParameter(1, java.sql.Types.NUMERIC);
            stmt.setString(2, numero);
            stmt.setInt(3, piso);
            stmt.setString(4, tipo);
            stmt.setDouble(5, precio);
            stmt.setString(6, estado);

            stmt.execute();
            return (Number) stmt.getObject(1);
            
        }
    }
}

// Método del botón (manejador de evento)
private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
    // Validación de campos vacíos
    if (numhab_field.getText().isEmpty() || 
        Pisohab_field.getSelectedIndex()== 0 || 
        TipoHab_Field.getSelectedIndex()== 0|| 
        Precio_Field.getText().isEmpty() || 
        Estado_field.getSelectedIndex()== 0) {

        JOptionPane.showMessageDialog(this, 
            "Todos los campos son obligatorios", 
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        // Obtener valores de los campos
        String numero = numhab_field.getText();
        int piso = Integer.parseInt((String)Pisohab_field.getSelectedItem());
        String tipo = (String) TipoHab_Field.getSelectedItem();
        double precio = Double.parseDouble(Precio_Field.getText());
        String estado = (String)Estado_field.getSelectedItem();
        
        // Registrar la habitación
        Number idInsertado = registrarHabitacion(numero, piso, tipo, precio, estado);

        if (idInsertado != null) { // Verificar que la inserción fue exitosa
            // Actualizar primero el próximo ID
            llenarProximoID();

            // Mostrar mensaje con el ID asignado
            JOptionPane.showMessageDialog(this, 
                "Habitación registrada exitosamente con ID: " + idInsertado, 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Error: No se pudo registrar la habitación", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, 
            "Error en formato numérico (piso o precio)", 
            "Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, 
            "Error al conectar con la base de datos: " + ex.getMessage(), 
            "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
}
    // Método para limpiar los campos después de guardar
    private void limpiarCampos() {
        numhab_field.setText("");
        Pisohab_field.setSelectedIndex(0);
        TipoHab_Field.setSelectedIndex(0);
        Precio_Field.setText("");
        Estado_field.setSelectedIndex(0);
        numhab_field.requestFocus(); // Poner foco en el primer campo

    }                                        

    private void numhab_fieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_numhab_fieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_numhab_fieldActionPerformed

    private void Pisohab_fieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pisohab_fieldActionPerformed
        // TODO add your handling code here:
        numhab_field.setText((String)Pisohab_field.getSelectedItem());
    }//GEN-LAST:event_Pisohab_fieldActionPerformed

    private void Estado_fieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Estado_fieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Estado_fieldActionPerformed

    private void TipoHab_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TipoHab_FieldActionPerformed
        // TODO add your handling code here:
        if ("Individual".equals((String) TipoHab_Field.getSelectedItem())){
            Precio_Field.setText("50.00");
        }
        if ("Doble".equals((String) TipoHab_Field.getSelectedItem())){
            Precio_Field.setText("80.00");
        }
        if ("Suite".equals((String) TipoHab_Field.getSelectedItem())){
            Precio_Field.setText("100.00");
        }
        if ("Familiar".equals((String) TipoHab_Field.getSelectedItem())){
            Precio_Field.setText("120.00");
        }
    }//GEN-LAST:event_TipoHab_FieldActionPerformed

    private void idhab_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idhab_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idhab_FieldActionPerformed

    private void jButton1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jButton1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1KeyTyped

    private void idhab_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_idhab_FieldKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_idhab_FieldKeyTyped

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(RegistrarHabitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegistrarHabitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegistrarHabitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegistrarHabitacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                RegistrarHabitacion dialog = new RegistrarHabitacion(new javax.swing.JFrame(), true);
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Estado_field;
    private javax.swing.JComboBox<String> Pisohab_field;
    private javax.swing.JTextField Precio_Field;
    private javax.swing.JComboBox<String> TipoHab_Field;
    private javax.swing.JTextField idhab_Field;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField numhab_field;
    // End of variables declaration//GEN-END:variables
}
