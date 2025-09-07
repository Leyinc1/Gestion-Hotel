
package hotel;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;
import java.awt.event.ActionListener;  // Para ActionListener
import java.awt.event.ActionEvent;    // Para ActionEvent (si también lo usas)
import java.sql.Connection;        // Asegúrate de que este exista
import java.sql.DriverManager;     // Asegúrate de que este exista
import java.sql.SQLException;      // Asegúrate de que este exista
import javax.swing.JOptionPane;

public class HOTEL extends javax.swing.JFrame {
    private Timer fadeTimer;
    /**
     * Creates new form VENTANA
     */
    public HOTEL(boolean esSuperusuario) {
        initComponents();
        //-----tamaño de la ventana a mostrar-----
        this.pack(); // Ajusta automáticamente al tamaño de los componentes
        this.setLocationRelativeTo(null); // Centra la ventana en pantalla
        this.setResizable(false);
        btn_empleado.setVisible(esSuperusuario);
        btn_usuario.setVisible(esSuperusuario);
        jLabel6.setVisible(esSuperusuario);
        
        saludoField.setText("Bienvenido, " + LoginHotel.nombreUsuario + "!");
        setImagenEscalada(jLabel3, "/IMAGENES/cancun-1249306_1280.jpg");
        
        
        btn_habitacion.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/hotel-1330834_1280.jpg"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        
        btn_empleado.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/receptionists-5975962_1280.jpg"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        
        btn_reserva.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/bar.jpg"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        btn_serviciosExtras.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/hotel2.jpg"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        
        btn_usuario.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/USUARIOS.PNG"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        
        btn_cliente.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ImageIcon nuevaImagen = new ImageIcon(getClass().getResource("/IMAGENES/clientes.png"));
                fadeToImage(jLabel3, nuevaImagen, 600);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"));
                fadeToImage(jLabel3, iconoDefault, 600);
            }
        });
        
        jLabel3.setOpaque(false);
        jLabel3.setFocusable(false);
        
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this cod. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBox1 = new javax.swing.JCheckBox();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        saludoField = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btn_reserva = new javax.swing.JButton();
        btn_habitacion = new javax.swing.JButton();
        btn_serviciosExtras = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        btn_empleado = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        btn_usuario = new javax.swing.JButton();
        btn_cliente = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        jCheckBox1.setText("jCheckBox1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(153, 153, 0));
        jLabel1.setFont(new java.awt.Font("Blackadder ITC", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SIX STARS");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(360, 10, 310, 60);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/logo1.jpg"))); // NOI18N
        jPanel1.add(jLabel4);
        jLabel4.setBounds(0, 0, 225, 124);

        jLabel5.setBackground(new java.awt.Color(153, 153, 0));
        jLabel5.setFont(new java.awt.Font("Blackadder ITC", 1, 48)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("hotel resort");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(410, 60, 188, 32);

        saludoField.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        saludoField.setForeground(new java.awt.Color(255, 255, 255));
        saludoField.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        saludoField.setText("Hola, Usuario");
        jPanel1.add(saludoField);
        saludoField.setBounds(750, 30, 240, 60);

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 120));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 327, 211, -1));

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));
        jPanel2.setMinimumSize(new java.awt.Dimension(225, 383));
        jPanel2.setPreferredSize(new java.awt.Dimension(225, 383));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_reserva.setText("RESERVAS");
        btn_reserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_reservaActionPerformed(evt);
            }
        });
        jPanel2.add(btn_reserva, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 390, 60));

        btn_habitacion.setText("HABITACIÓN");
        btn_habitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_habitacionActionPerformed(evt);
            }
        });
        jPanel2.add(btn_habitacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 390, 60));

        btn_serviciosExtras.setText("SERVICIOS EXTRAS");
        btn_serviciosExtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_serviciosExtrasActionPerformed(evt);
            }
        });
        jPanel2.add(btn_serviciosExtras, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 390, 60));

        jButton1.setText("Cerrar sesión");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 590, -1, -1));

        jLabel6.setBackground(new java.awt.Color(204, 204, 204));
        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("GESTIÓN DE EMPLEADOS Y USUARIOS:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 270, 70));

        btn_empleado.setText("EMPLEADOS");
        btn_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_empleadoActionPerformed(evt);
            }
        });
        jPanel2.add(btn_empleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 390, 60));

        jLabel7.setBackground(new java.awt.Color(204, 204, 204));
        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("QUE ACCIÓN DESEA REALIZAR:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, -10, 210, 70));

        btn_usuario.setText("USUARIOS");
        btn_usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_usuarioActionPerformed(evt);
            }
        });
        jPanel2.add(btn_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 390, 60));

        btn_cliente.setText("CLIENTES");
        btn_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_clienteActionPerformed(evt);
            }
        });
        jPanel2.add(btn_cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 390, 60));

        btnReportes.setText("REPORTES");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });
        jPanel2.add(btnReportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 390, 60));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 390, 640));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/cancun-1249306_1280.jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 120, 610, 640));

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void btn_habitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_habitacionActionPerformed
    HABITACION v3 = new HABITACION();
        v3.setVisible(true);
        this.setVisible(false);           // TODO add your handling code here:
    }//GEN-LAST:event_btn_habitacionActionPerformed

    private void btn_serviciosExtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_serviciosExtrasActionPerformed
    SERVICIOS_EXTRAS v4 = new  SERVICIOS_EXTRAS();
        v4.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btn_serviciosExtrasActionPerformed

    private void btn_reservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_reservaActionPerformed
    RESERVA v2 = new RESERVA();
        v2.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btn_reservaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        LoginHotel v5 = new LoginHotel();
        v5.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btn_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_empleadoActionPerformed
        // TODO add your handling code here:
        EMPLEADO v6 = new EMPLEADO();
        v6.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btn_empleadoActionPerformed

    private void btn_usuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_usuarioActionPerformed
        // TODO add your handling code here:
        USUARIO v7 = new USUARIO();
        v7.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btn_usuarioActionPerformed

    private void btn_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_clienteActionPerformed
        // TODO add your handling code here:
        CLIENTE v8 = new CLIENTE();
        v8.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btn_clienteActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        REPORTES v10 = new REPORTES();
        v10.setVisible(true);
        this.setVisible(false);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnReportesActionPerformed
    
    public void fadeToImage(JLabel label, ImageIcon nuevaImagen, int duracionMs) {
        
        if (fadeTimer != null && fadeTimer.isRunning()) {
            fadeTimer.stop();
        }
    
    Image imagenAnterior = ((ImageIcon) label.getIcon()).getImage();
    Image imagenNueva = nuevaImagen.getImage();
    
    fadeTimer = new Timer(duracionMs / 20, new ActionListener() {
        float alpha = 0;
        
        @Override
        public void actionPerformed(ActionEvent e) {
            alpha += 0.05f;
            
            // Asegura que alpha esté entre 0 y 1
            alpha = Math.min(alpha, 1.0f);  // ← ¡Corrección clave!
            
            BufferedImage combinado = new BufferedImage(
                label.getWidth(), label.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = combinado.createGraphics();
            
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f - alpha));
            g2.drawImage(imagenAnterior, 0, 0, label.getWidth(), label.getHeight(), null);
            
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2.drawImage(imagenNueva, 0, 0, label.getWidth(), label.getHeight(), null);
            
            g2.dispose();
            label.setIcon(new ImageIcon(combinado));
            
            if (alpha >= 1.0f) {
                ((Timer)e.getSource()).stop();  
            }
        }
    });
    fadeTimer.setRepeats(true);
    fadeTimer.start();
}
    public void setImagenEscalada(JLabel label, String ruta) {
        ImageIcon original = new ImageIcon(getClass().getResource(ruta));
        Image imagen = original.getImage().getScaledInstance(
                label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(imagen));
    }

    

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
            java.util.logging.Logger.getLogger(HOTEL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HOTEL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HOTEL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HOTEL.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HOTEL(true).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btn_cliente;
    private javax.swing.JButton btn_empleado;
    private javax.swing.JButton btn_habitacion;
    private javax.swing.JButton btn_reserva;
    private javax.swing.JButton btn_serviciosExtras;
    private javax.swing.JButton btn_usuario;
    private javax.swing.JButton jButton1;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    private javax.swing.JLabel saludoField;
    // End of variables declaration//GEN-END:variables
}
