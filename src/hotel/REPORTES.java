/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package hotel;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.Desktop;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
import java.sql.Types;

/**
 *
 * @author PC
 */
public class REPORTES extends javax.swing.JFrame {

    private Connection dbConnection;

    public enum TipoReporte {
        CLIENTES("Reporte de Clientes", "{call dbo.sp_GenerarReporteClientesHTMLPuro(?)}", "DNI"),
        EMPLEADOS("Reporte de Empleados", "{call dbo.sp_GenerarReporteEmpleadosHTMLPuro(?)}", "DNI"),
        RESERVAS("Reporte de Reservas", "{call dbo.sp_GenerarReporteReservasHTMLPuro(?)}", "ID"),
        HABITACIONES("Reporte de Habitaciones", "{call dbo.sp_GenerarReporteHabitacionesHTMLPuro(?)}", "ID");

        private final String friendlyName;
        private final String spCallSyntax;
        private final String filterType;

        TipoReporte(String friendlyName, String spCallSyntax, String filterType) {
            this.friendlyName = friendlyName;
            this.spCallSyntax = spCallSyntax;
            this.filterType = filterType;
        }

        public String getFriendlyName() { return friendlyName; }
        public String getSpCallSyntax() { return spCallSyntax; }
        public String getFilterType() { return filterType; }

        public static String[] getFriendlyNamesArray() {
            TipoReporte[] values = TipoReporte.values();
            String[] names = new String[values.length];
            for (int i = 0; i < values.length; i++) {
                names[i] = values[i].getFriendlyName();
            }
            return names;
        }
        
        public static TipoReporte fromFriendlyName(String friendlyName) {
            for (TipoReporte tipo : values()) {
                if (tipo.getFriendlyName().equals(friendlyName)) {
                    return tipo;
                }
            }
            return null;
        }
    }

    public enum AccionReporte {
        VER_EN_NAVEGADOR
    }

    /**
     * Constructor principal que recibe una conexión existente.
     * @param connection La conexión a la base de datos ya establecida.
     */
    public REPORTES(Connection connection) {
        initComponents();
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Error: Se ha recibido una conexión no válida.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            disableForm();
        } else {
            this.dbConnection = connection;
        }
        setupForm();
    }

    /**
     * Constructor sin argumentos. Intenta establecer su propia conexión.
     * Esto hace que la clase sea más robusta si se llama desde otros JFrames.
     */
    public REPORTES() {
        initComponents();
        try {
            this.dbConnection = connectToDatabase();
            System.out.println("Conexión establecida desde el constructor sin argumentos.");
        } catch (SQLException e) {
            this.dbConnection = null;
            System.err.println("Fallo al conectar desde el constructor sin argumentos: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos.\n" + e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            disableForm();
        }
        setupForm();
    }
    
    /**
     * Centraliza la configuración inicial del formulario.
     */
    private void setupForm() {
        // Llenar el ComboBox con los nombres de los reportes
        cbTipoReporte.removeAllItems();
        for (String nombreReporte : TipoReporte.getFriendlyNamesArray()) {
            cbTipoReporte.addItem(nombreReporte);
        }
        
        if (this.dbConnection != null && cbTipoReporte.getItemCount() > 0) {
            cbTipoReporte.setSelectedIndex(0);
            updateFiltroComponents();
        }

        this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btngrpReporte.add(jRadioButton1);
        btngrpReporte.add(jRadioButton2);
        jRadioButton1.setSelected(true);
        jRadioButton2.setEnabled(false);
    }
    
    /**
     * Deshabilita los componentes del formulario en caso de error de conexión.
     */
    private void disableForm() {
        jButton1.setEnabled(false);
        cbTipoReporte.setEnabled(false);
        jTextField1.setEnabled(false);
        lblIdentificador.setText("Sin Conexión");
    }

    /**
     * Establece una conexión con la base de datos.
     * @return un objeto Connection.
     * @throws SQLException si la conexión falla.
     */
    private static Connection connectToDatabase() throws SQLException {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Hotel;user=sa;password=123456789;encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btngrpReporte = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbTipoReporte = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblIdentificador = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jPanel2.setBackground(new java.awt.Color(0, 51, 51));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Reportes");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(319, 319, 319)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
        );

        cbTipoReporte.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cbTipoReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTipoReporteActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(0, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Seleccionar Tipo de reporte");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(0, 102, 102));

        lblIdentificador.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblIdentificador.setForeground(new java.awt.Color(255, 255, 255));
        lblIdentificador.setText("Filtrar por ...");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdentificador)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdentificador)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jPanel6.setBackground(new java.awt.Color(0, 102, 102));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Seleccionar Formato de Reporte");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(7, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel5.setBackground(new java.awt.Color(20, 129, 129));

        jRadioButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jRadioButton1.setForeground(new java.awt.Color(255, 255, 255));
        jRadioButton1.setText("HTML");

        jRadioButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jRadioButton2.setForeground(new java.awt.Color(255, 255, 255));
        jRadioButton2.setText("PDF");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jRadioButton1)
                .addGap(41, 41, 41)
                .addComponent(jRadioButton2)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton1))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jButton1.setText("Generar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbTipoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(23, 23, 23)
                        .addComponent(cbTipoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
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

    private void cbTipoReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTipoReporteActionPerformed
        updateFiltroComponents();
    }//GEN-LAST:event_cbTipoReporteActionPerformed
    
    private void updateFiltroComponents() {
        String selectedReportName = (String) cbTipoReporte.getSelectedItem();
        if (selectedReportName == null) {
            lblIdentificador.setText("Filtro:");
            jTextField1.setText("");
            jTextField1.setEnabled(false);
            return;
        }

        TipoReporte selectedTipoReporte = TipoReporte.fromFriendlyName(selectedReportName);

        if (selectedTipoReporte != null) {
            String tipoFiltro = selectedTipoReporte.getFilterType();
            if ("DNI".equals(tipoFiltro) || "ID".equals(tipoFiltro)) {
                 lblIdentificador.setText("Filtrar por " + tipoFiltro + ":");
                 jTextField1.setText("");
                 jTextField1.setEnabled(true);
            } else {
                 lblIdentificador.setText("Sin Filtro:");
                 jTextField1.setText("");
                 jTextField1.setEnabled(false);
            }
        } else {
            lblIdentificador.setText("Filtro:");
            jTextField1.setText("");
            jTextField1.setEnabled(false);
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (dbConnection == null) {
            JOptionPane.showMessageDialog(this, "La conexión a la base de datos no está establecida.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            if (dbConnection.isClosed()) {
                JOptionPane.showMessageDialog(this, "La conexión a la base de datos está cerrada. Intente reiniciar la aplicación.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al verificar el estado de la conexión: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }
        
        String selectedReportName = (String) cbTipoReporte.getSelectedItem();
        TipoReporte tipoReporte = TipoReporte.fromFriendlyName(selectedReportName);

        if (tipoReporte == null) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un tipo de reporte válido.", "Selección Inválida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String filtroValor = jTextField1.getText().trim();
        boolean exito = generarYGuardarReporteHTMLDesdeSP(tipoReporte, filtroValor);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Reporte generado y abierto con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo generar el reporte. Consulte la consola para más detalles.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private boolean generarYGuardarReporteHTMLDesdeSP(TipoReporte tipoReporte, String filtroValor) {
        String reportFileName = "reporte_" + tipoReporte.name().toLowerCase() + ".html";

        try (CallableStatement cstmt = dbConnection.prepareCall(tipoReporte.getSpCallSyntax())) {
            String tipoFiltro = tipoReporte.getFilterType();
            
            if (filtroValor == null || filtroValor.isEmpty()) {
                if ("DNI".equals(tipoFiltro)) {
                    cstmt.setNull(1, Types.VARCHAR);
                } else if ("ID".equals(tipoFiltro)) {
                    cstmt.setNull(1, Types.INTEGER);
                }
            } else {
                 if ("DNI".equals(tipoFiltro)) {
                    cstmt.setString(1, filtroValor);
                } else if ("ID".equals(tipoFiltro)) {
                    try {
                        cstmt.setInt(1, Integer.parseInt(filtroValor));
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "El valor para el filtro ID debe ser un número.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                        return false;
                    }
                }
            }
            
            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    String htmlContent = rs.getString("HTML_Reporte_Output");
                     if (htmlContent == null || htmlContent.trim().isEmpty()){
                         System.out.println("El SP devolvió contenido HTML vacío o nulo para el filtro: " + filtroValor);
                         JOptionPane.showMessageDialog(this, "No se encontraron datos para el filtro especificado.", "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
                         return false;
                     }
                    return guardarYAbrirHTML(htmlContent, reportFileName);
                } else {
                    System.out.println("El SP no devolvió ninguna fila.");
                    JOptionPane.showMessageDialog(this, "No se encontraron datos para el filtro especificado.", "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
            }
        } catch (SQLException se) {
            System.err.println("Error de SQL al llamar al SP '" + tipoReporte.getSpCallSyntax() + "': " + se.getMessage());
            se.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error inesperado al generar el reporte: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    private boolean guardarYAbrirHTML(String htmlContent, String fileName) {
        try {
            File reportFile = new File(fileName);
            try (FileWriter writer = new FileWriter(reportFile)) {
                writer.write(htmlContent);
                System.out.println("Reporte HTML guardado en: " + reportFile.getAbsolutePath());
            }

            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(reportFile.toURI());
                return true;
            } else {
                System.out.println("La acción BROWSE no es compatible. Abre el archivo manualmente: " + reportFile.getAbsolutePath());
                JOptionPane.showMessageDialog(null, "No se pudo abrir el navegador. El reporte se guardó en:\n" + reportFile.getAbsolutePath(), "Acción no Soportada", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        } catch (IOException e) {
            System.err.println("Error al guardar o abrir el archivo HTML: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(REPORTES.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new REPORTES().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btngrpReporte;
    private javax.swing.JComboBox<String> cbTipoReporte;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblIdentificador;
    // End of variables declaration//GEN-END:variables
}