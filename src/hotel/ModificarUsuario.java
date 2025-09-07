/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package hotel;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Image;
import java.awt.Toolkit;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.text.*;

/**
 *
 * @author yoelm
 */
public class ModificarUsuario extends javax.swing.JDialog {

    /**
     * Creates new form ModificarUsuario
     */
    private Connection conexion;
    private int idUsuarioActual;

    public ModificarUsuario(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.pack(); // Ajusta automáticamente al tamaño de los componentes
        this.setLocationRelativeTo(null); // Centra la ventana en pantalla
        this.setResizable(false);
        setImagenEscalada(jLabel2, "/IMAGENES/user.png");
        setDefaultCloseOperation(RegistrarEmpleado.DISPOSE_ON_CLOSE);
        
        configurarValidacionDNI();
        deshabilitarCamposUsuario();
        try {
            conexion = conectarBD();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al conectar con la base de datos: " + ex.getMessage(), 
                "Error de conexión", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void setImagenEscalada(JLabel label, String ruta) {
        ImageIcon original = new ImageIcon(getClass().getResource(ruta));
        Image imagen = original.getImage().getScaledInstance(
                label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(imagen));
    }
    
    private void deshabilitarCamposUsuario() {
        IDField.setEnabled(false);
        usuarioField.setEnabled(false);
        contrasenaField.setEnabled(false);
        SiRbtn.setEnabled(false);
        NoRbtn.setEnabled(false);
        activoRbtn.setEnabled(false);
        inactivoRbtn.setEnabled(false);
        modificarBtn.setEnabled(false);
    }
    
    private void habilitarCamposUsuario() {
        IDField.setEnabled(false); // ID se autogenera
        usuarioField.setEnabled(true);
        contrasenaField.setEnabled(true);
        SiRbtn.setEnabled(true);
        NoRbtn.setEnabled(true);
        activoRbtn.setEnabled(true);
        inactivoRbtn.setEnabled(true);
        modificarBtn.setEnabled(true);
    }
    
    private Connection conectarBD() throws SQLException {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Hotel;user=sa;password=123456789;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "123456789";
        return DriverManager.getConnection(url, user, password);
    }
    
    private void configurarValidacionDNI() {
        DNIField.setDocument(new PlainDocument() {
            @Override
            public void insertString(int offs, String str, AttributeSet a) 
                throws BadLocationException {
                if (str == null) return;

                // Solo permite dígitos y longitud máxima de 8 caracteres
                if (str.matches("\\d+") && (getLength() + str.length()) <= 8) {
                    super.insertString(offs, str, a);
                } else {
                    Toolkit.getDefaultToolkit().beep(); // Sonido de error
                }
            }
        });
    }
    
    private void limpiarCampos() {
        nombreField.setText("");
        IDField.setText("");
        usuarioField.setText("");
        contrasenaField.setText("");
        buttonGroup1.clearSelection();
        buttonGroup2.clearSelection();
        deshabilitarCamposUsuario();
    }

    private void buscarEmpleadoConUsuario(String dni) {
        try {
            CallableStatement cstmt = conexion.prepareCall("{call sp_buscar_empleado_con_usuario(?)}");
            cstmt.setString(1, dni);
            ResultSet rs = cstmt.executeQuery();
            
            if (rs.next()) {
                idUsuarioActual = rs.getInt("id_usuario");
                nombreField.setText(rs.getString("nombre_empleado"));
                IDField.setText(String.valueOf(idUsuarioActual));
                usuarioField.setText(rs.getString("usuario"));
                
                // Configurar radio buttons según los valores de la BD
                boolean activo = rs.getBoolean("activo");
                if (activo) {
                    activoRbtn.setSelected(true);
                } else {
                    inactivoRbtn.setSelected(true);
                }
                
                boolean superUsuario = rs.getBoolean("es_superusuario");
                if (superUsuario) {
                    SiRbtn.setSelected(true);
                } else {
                    NoRbtn.setSelected(true);
                }
                
                habilitarCamposUsuario();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se encontró un empleado con usuario registrado para este DNI", 
                    "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error al buscar empleado: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarUsuario() {
        if (validarCampos()) {
            try {
                String nuevoUsuario = usuarioField.getText().trim();
                String nuevaContrasena = contrasenaField.getText().trim();
                boolean activo = activoRbtn.isSelected();
                boolean superUsuario = SiRbtn.isSelected();
                
                CallableStatement cstmt = conexion.prepareCall("{call sp_actualizar_usuario(?, ?, ?, ?, ?)}");
                cstmt.setInt(1, idUsuarioActual);
                cstmt.setString(2, nuevoUsuario);
                cstmt.setString(3, nuevaContrasena);
                cstmt.setBoolean(4, activo);
                cstmt.setBoolean(5, superUsuario);
                
                ResultSet rs = cstmt.executeQuery();
                if (rs.next()) {
                    String mensaje = rs.getString("Mensaje");
                    if (mensaje.startsWith("Éxito")) {
                        JOptionPane.showMessageDialog(this, 
                            mensaje.substring(8), // Remover prefijo "Éxito: "
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                        limpiarCampos();
                    } else {
                        JOptionPane.showMessageDialog(this, 
                            mensaje.substring(7), // Remover prefijo "Error: "
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error al actualizar usuario: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private boolean validarCampos() {
        if (usuarioField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre de usuario", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (contrasenaField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una contraseña", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (!activoRbtn.isSelected() && !inactivoRbtn.isSelected()) {
            JOptionPane.showMessageDialog(this, "Seleccione un estado (Activo/Inactivo)", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (!SiRbtn.isSelected() && !NoRbtn.isSelected()) {
            JOptionPane.showMessageDialog(this, "Seleccione tipo de usuario (Superusuario/No)", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        return true;
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        DNIField = new javax.swing.JTextField();
        BuscarBtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        nombreField = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        contrasenaField = new javax.swing.JTextField();
        IDField = new javax.swing.JTextField();
        usuarioField = new javax.swing.JTextField();
        inactivoRbtn = new javax.swing.JRadioButton();
        NoRbtn = new javax.swing.JRadioButton();
        activoRbtn = new javax.swing.JRadioButton();
        SiRbtn = new javax.swing.JRadioButton();
        modificarBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setBackground(new java.awt.Color(153, 153, 0));
        jLabel1.setFont(new java.awt.Font("Castellar", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("MODIFICAR usuario");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 70));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Permisos de super usuario:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, -1, -1));

        DNIField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DNIFieldActionPerformed(evt);
            }
        });
        jPanel1.add(DNIField, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 90, 130, -1));

        BuscarBtn.setText("Buscar");
        BuscarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarBtnActionPerformed(evt);
            }
        });
        jPanel1.add(BuscarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, -1, -1));

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Ingrese el DNI del Empleado:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        nombreField.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(nombreField, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 160, 160, 20));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Usuario:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Contraseña:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, -1, -1));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Estado:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("ID Usuario:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, -1, -1));

        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Nombre del Empleado:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));
        jPanel1.add(contrasenaField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 140, -1));

        IDField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDFieldActionPerformed(evt);
            }
        });
        jPanel1.add(IDField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 190, 140, -1));
        jPanel1.add(usuarioField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 220, 140, -1));

        buttonGroup1.add(inactivoRbtn);
        inactivoRbtn.setForeground(new java.awt.Color(255, 255, 255));
        inactivoRbtn.setText("Inactivo");
        inactivoRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inactivoRbtnActionPerformed(evt);
            }
        });
        jPanel1.add(inactivoRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 280, -1, -1));

        buttonGroup2.add(NoRbtn);
        NoRbtn.setForeground(new java.awt.Color(255, 255, 255));
        NoRbtn.setText("No");
        NoRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoRbtnActionPerformed(evt);
            }
        });
        jPanel1.add(NoRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 310, -1, -1));

        buttonGroup1.add(activoRbtn);
        activoRbtn.setForeground(new java.awt.Color(255, 255, 255));
        activoRbtn.setText("Activo");
        activoRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                activoRbtnActionPerformed(evt);
            }
        });
        jPanel1.add(activoRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, -1, -1));

        buttonGroup2.add(SiRbtn);
        SiRbtn.setForeground(new java.awt.Color(255, 255, 255));
        SiRbtn.setText("Sí");
        SiRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SiRbtnActionPerformed(evt);
            }
        });
        jPanel1.add(SiRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 310, -1, -1));

        modificarBtn.setText("MODIFICAR");
        modificarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarBtnActionPerformed(evt);
            }
        });
        jPanel1.add(modificarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 350, 130, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void DNIFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DNIFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DNIFieldActionPerformed

    private void BuscarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarBtnActionPerformed
        // TODO add your handling code here:
        if (!DNIField.getText().isEmpty()) {
            buscarEmpleadoConUsuario(DNIField.getText());
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese el DNI del empleado",
                "Campo requerido", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_BuscarBtnActionPerformed

    private void IDFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDFieldActionPerformed

    private void inactivoRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inactivoRbtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inactivoRbtnActionPerformed

    private void NoRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoRbtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoRbtnActionPerformed

    private void activoRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_activoRbtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_activoRbtnActionPerformed

    private void SiRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SiRbtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SiRbtnActionPerformed

    private void modificarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarBtnActionPerformed
        modificarUsuario();
    }//GEN-LAST:event_modificarBtnActionPerformed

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
            java.util.logging.Logger.getLogger(ModificarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ModificarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ModificarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ModificarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ModificarUsuario dialog = new ModificarUsuario(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton BuscarBtn;
    private javax.swing.JTextField DNIField;
    private javax.swing.JTextField IDField;
    private javax.swing.JRadioButton NoRbtn;
    private javax.swing.JRadioButton SiRbtn;
    private javax.swing.JRadioButton activoRbtn;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JTextField contrasenaField;
    private javax.swing.JRadioButton inactivoRbtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton modificarBtn;
    private javax.swing.JLabel nombreField;
    private javax.swing.JTextField usuarioField;
    // End of variables declaration//GEN-END:variables
}
