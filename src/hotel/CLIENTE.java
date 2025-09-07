package hotel;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.Date;
import java.awt.Toolkit;

public class CLIENTE extends javax.swing.JFrame {

    /**
     * Creates new form CLIENTE
     */
    public CLIENTE() {
        initComponents();
        //-----tamaño de la ventana a mostrar-----        
        this.setSize(685, 705);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        
        configurarTabla();
        aplicarTemaVerde();
        configurarEnterBuscar();
    }
    
    private void configurarEnterBuscar() {
    buscarCliente.addKeyListener(new java.awt.event.KeyAdapter() {
        @Override
        public void keyPressed(java.awt.event.KeyEvent evt) {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                // Simular click en el botón buscar
                btn_buscar.doClick();
            }
        }
    });
    }
    
        // Método para establecer la conexión a la base de datos
   private Connection conectarBD() throws java.sql.SQLException {
       String url = "jdbc:sqlserver://localhost:1433;databaseName=Hotel;user=sa;password=123456789;encrypt=true;trustServerCertificate=true";
       String user = "sa";
       String password = "123456789";
       return DriverManager.getConnection(url, user, password);
   }

// Agregar este método después del constructor CLIENTE()
private void configurarTabla() {
    DefaultTableModel modelo = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Hace que todas las celdas no sean editables
        }
    };
    
    // Definir las columnas según tu tabla actual
    modelo.addColumn("ID CLIENTE");
    modelo.addColumn("DNI");
    modelo.addColumn("NOMBRE");
    modelo.addColumn("FECHA NACIMIENTO");
    modelo.addColumn("SEXO");
    modelo.addColumn("TELEFONO");
    modelo.addColumn("EMAIL");
    
    jTable1.setModel(modelo);
}

// Método para buscar cliente por DNI
private void buscarClientePorDNI() {
    String dni = buscarCliente.getText().trim();
    
    // Validar que se haya ingresado un DNI
    if (dni.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, ingrese un DNI para buscar", 
                                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // Limpiar la tabla antes de la búsqueda
    limpiarTabla();
    
    // Consulta SQL
    String sql = "SELECT ID_Cliente, DNI, Nombre, FechaNacimiento, Sexo, Telefono, Email " +
                 "FROM Cliente WHERE DNI = ?";
    
    Connection conexion = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    try {
        conexion = conectarBD();
        pst = conexion.prepareStatement(sql);
        pst.setString(1, dni);
        
        rs = pst.executeQuery();
        
        if (rs.next()) {
            // Cliente encontrado, mostrar datos en la tabla
            mostrarClienteEnTabla(rs);
        } else {
            // Cliente no encontrado
            JOptionPane.showMessageDialog(this, "No se encontró ningún cliente con el DNI: " + dni, 
                                        "Cliente no encontrado", JOptionPane.INFORMATION_MESSAGE);
        }
        
    } catch (java.sql.SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al buscar cliente: " + e.getMessage(), 
                                    "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    } finally {
        // Cerrar recursos
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conexion != null) conexion.close();
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }
}

// Método para mostrar los datos del cliente en la tabla
private void mostrarClienteEnTabla(ResultSet rs) {
    try {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        
        // Agregar fila con los datos del cliente
        Object[] fila = new Object[7];
        fila[0] = rs.getInt("ID_Cliente");
        fila[1] = rs.getString("DNI");
        fila[2] = rs.getString("Nombre");
        fila[3] = rs.getDate("FechaNacimiento");
        fila[4] = rs.getString("Sexo");
        fila[5] = rs.getString("Telefono");
        fila[6] = rs.getString("Email");
        
        modelo.addRow(fila);
        
    } catch (java.sql.SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al mostrar datos: " + e.getMessage(), 
                                    "Error", JOptionPane.ERROR_MESSAGE);
    }
}
private void aplicarTemaVerde() {
    // Hacer la tabla opaca
    jTable1.setOpaque(true);
    
    // Colores mejorados para mejor contraste
    java.awt.Color fondoTabla = new java.awt.Color(245, 250, 245);        // Verde muy muy claro
    java.awt.Color textoNormal = new java.awt.Color(25, 25, 25);          // Texto casi negro para buena legibilidad
    java.awt.Color fondoEncabezado = new java.awt.Color(0, 102, 102);     // Verde del encabezado
    java.awt.Color textoEncabezado = new java.awt.Color(0,0,0);           // Texto negro en encabezado
    java.awt.Color fondoSeleccion = new java.awt.Color(144, 238, 144);    // Verde claro para selección
    java.awt.Color textoSeleccion = new java.awt.Color(0, 0, 0);          // Texto negro en selección
    java.awt.Color colorGrid = new java.awt.Color(200, 230, 200);         // Grid verde suave
    
    // Configuración básica de la tabla
    jTable1.setBackground(fondoTabla);
    jTable1.setForeground(textoNormal);
    jTable1.setSelectionBackground(fondoSeleccion);
    jTable1.setSelectionForeground(textoSeleccion);
    jTable1.setGridColor(colorGrid);
    
    // Configuración del encabezado
    jTable1.getTableHeader().setBackground(fondoEncabezado);
    jTable1.getTableHeader().setForeground(textoEncabezado);
    jTable1.getTableHeader().setOpaque(true);
    
    // Renderer personalizado para todas las celdas
    jTable1.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Hacer el renderer opaco
            setOpaque(true);
            
            if (isSelected) {
                setBackground(fondoSeleccion);
                setForeground(textoSeleccion);
                
                // Borde para la celda seleccionada (opcional)
                setBorder(javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(0, 102, 102), 1));
            } else {
                setBackground(fondoTabla);
                setForeground(textoNormal);
                
                // Borde normal
                setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 5, 2, 5));
            }
            
            return this;
        }
    });
    
    // Configurar renderers para tipos específicos si los tienes
    jTable1.setDefaultRenderer(Integer.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setOpaque(true);
            
            if (isSelected) {
                setBackground(fondoSeleccion);
                setForeground(textoSeleccion);
            } else {
                setBackground(fondoTabla);
                setForeground(textoNormal);
            }
            
            // Alinear números a la derecha
            setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
            
            return this;
        }
    });
    
    // Configurar el JScrollPane si existe
    if (jTable1.getParent() instanceof javax.swing.JViewport) {
        javax.swing.JViewport viewport = (javax.swing.JViewport) jTable1.getParent();
        viewport.setBackground(fondoTabla);
        
        if (viewport.getParent() instanceof javax.swing.JScrollPane) {
            javax.swing.JScrollPane scrollPane = (javax.swing.JScrollPane) viewport.getParent();
            scrollPane.setBackground(fondoTabla);
            scrollPane.getViewport().setBackground(fondoTabla);
            
            // Color de fondo del área vacía del scroll pane
            scrollPane.setOpaque(true);
        }
    }
    
    // Configuración adicional para mejorar la apariencia
    jTable1.setShowGrid(true);                           // Mostrar líneas de grid
    jTable1.setRowHeight(25);                           // Altura de fila más cómoda
    jTable1.setIntercellSpacing(new java.awt.Dimension(1, 1)); // Espaciado entre celdas
    
    // Fuente más legible (opcional)
    java.awt.Font fuenteTabla = new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 12);
    jTable1.setFont(fuenteTabla);
    jTable1.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
    
    // Actualizar la tabla
    jTable1.revalidate();
    jTable1.repaint();
}
// Método para limpiar la tabla
private void limpiarTabla() {
    DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
    modelo.setRowCount(0); // Elimina todas las filas
}

// Método adicional: Buscar al presionar Enter en el campo de texto
private void buscarClienteKeyPressed(java.awt.event.KeyEvent evt) {
    if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        buscarClientePorDNI();
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        buscarCliente = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        BTN_Registrar = new javax.swing.JButton();
        BTN_Modifcar = new javax.swing.JButton();
        BTN_Regresar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btn_buscar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));
        jPanel4.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Castellar", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CLIENTES");
        jPanel4.add(jLabel1);
        jLabel1.setBounds(110, 30, 290, 50);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/logo1.jpg"))); // NOI18N
        jPanel4.add(jLabel5);
        jLabel5.setBounds(480, 0, 180, 124);

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 120));

        jLabel3.setBackground(new java.awt.Color(0, 255, 204));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/clientes.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 120, 430, 340));

        jTable1.setBackground(new java.awt.Color(0, 153, 153));
        jTable1.setForeground(new java.awt.Color(0, 51, 51));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID CLIENTE", "DNI", "NOMBRE", "SEXO", "TELEFONO", "EMAIL"
            }
        ));
        jTable1.setSelectionBackground(new java.awt.Color(0, 255, 255));
        jTable1.setSelectionForeground(new java.awt.Color(0, 255, 255));
        jTable1.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 670, 160));

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("VER CLIENTE DNI");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 480, 98, 28));
        jPanel1.add(buscarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 480, 100, 28));

        jPanel3.setBackground(new java.awt.Color(0, 153, 153));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTN_Registrar.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        BTN_Registrar.setText("Registrar");
        BTN_Registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_RegistrarActionPerformed(evt);
            }
        });
        jPanel3.add(BTN_Registrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 240, 60));

        BTN_Modifcar.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N
        BTN_Modifcar.setText("Modificar");
        BTN_Modifcar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_ModifcarActionPerformed(evt);
            }
        });
        jPanel3.add(BTN_Modifcar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 240, 60));

        BTN_Regresar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BTN_Regresar.setText("<< Regresar");
        BTN_Regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_RegresarActionPerformed(evt);
            }
        });
        jPanel3.add(BTN_Regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 110, -1));

        jLabel2.setBackground(new java.awt.Color(204, 204, 204));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("OPCIONES:");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 130, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, -1, 270));

        btn_buscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_buscar.setText("Buscar");
        btn_buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_buscarActionPerformed(evt);
            }
        });
        jPanel1.add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 480, 110, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 686, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void BTN_RegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_RegistrarActionPerformed
        (new RegistrarCliente (this,true)).setVisible(true);
    }//GEN-LAST:event_BTN_RegistrarActionPerformed

    private void BTN_ModifcarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_ModifcarActionPerformed
        (new ModificarRegistrarCliente (this,true)).setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_BTN_ModifcarActionPerformed

    private void BTN_RegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_RegresarActionPerformed
    boolean esSuperusuario = LoginHotel.esSuperusuario;
    HOTEL v1 = new HOTEL(esSuperusuario);
        v1.setVisible(true);
        this.setVisible(false); 
    }//GEN-LAST:event_BTN_RegresarActionPerformed

    private void btn_buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_buscarActionPerformed
        // TODO add your handling code here:
        buscarClientePorDNI();
    }//GEN-LAST:event_btn_buscarActionPerformed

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
            java.util.logging.Logger.getLogger(CLIENTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CLIENTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CLIENTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CLIENTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CLIENTE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_Modifcar;
    private javax.swing.JButton BTN_Registrar;
    private javax.swing.JButton BTN_Regresar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JTextField buscarCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
