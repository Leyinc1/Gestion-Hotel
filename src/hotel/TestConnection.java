import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("Probando conexión a SQL Server...");
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("¡Conexión exitosa!");
            
            // Probamos una consulta simple
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT name FROM sys.tables")) {
                
                System.out.println("\nTablas en la base de datos 'Hotel':");
                while (rs.next()) {
                    System.out.println("- " + rs.getString("name"));
                }
            }
        } catch (SQLException e) {
            System.err.println("\nError de conexión:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código: " + e.getErrorCode());
            System.err.println("Estado SQL: " + e.getSQLState());
            
            // Mensajes específicos para problemas comunes
            if (e.getErrorCode() == 18456) {
                System.err.println("\nERROR: Credenciales incorrectas para el usuario 'sa'");
            } else if (e.getMessage().contains("Cannot open database")) {
                System.err.println("\nERROR: La base de datos 'Hotel' no existe");
            } else if (e.getMessage().contains("failed to connect")) {
                System.err.println("\nERROR: No se puede conectar al servidor SQL");
                System.err.println("Verifica que:");
                System.err.println("1. SQL Server esté corriendo");
                System.err.println("2. El puerto 1433 esté accesible");
                System.err.println("3. La autenticación SQL esté habilitada");
            }
        }
    }
}