import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Configuración para SQL Server local
    private static final String URL = "jdbc:sqlserver://localhost:1433;"
                                   + "databaseName=Hotel;"
                                   + "encrypt=true;"
                                   + "trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASSWORD = "123456789";
    
    static {
        try {
            // Registrar el driver (no necesario en JDBC 4.0+ pero recomendado)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException ex) {
            System.err.println("Error al cargar el driver JDBC");
            ex.printStackTrace();
        }
    }
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
}