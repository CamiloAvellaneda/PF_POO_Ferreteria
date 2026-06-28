package config;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {
    public static Connection conectar() {
    	try {
            String url = "jdbc:mysql://localhost:3306/ferreteria_db?serverTimezone=UTC&useSSL=false";
            return DriverManager.getConnection(url, "root", "passw0rd");
        } catch (Exception e) {
            System.err.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}