package dao;
import config.ConexionDB;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {
    
    public Usuario login(String user, String pass) throws Exception {
        Usuario usu = null;
        String sqlBuscar = "SELECT * FROM Usuarios WHERE username = ?";
        
        try (Connection con = ConexionDB.conectar();
             PreparedStatement psBuscar = con.prepareStatement(sqlBuscar)) {
             
            /*if (con == null) {
                throw new Exception("Error crítico: No hay conexión a la base de datos.");
            }*/
            
            psBuscar.setString(1, user);
            ResultSet rs = psBuscar.executeQuery();
            
            if (rs.next()) { 
                String estadoDB = rs.getString("estado");
                int intentosDB = rs.getInt("intentos_fallidos");
                String passDB = rs.getString("password");
                
                if (estadoDB.equals("BLOQUEADO")) {
                    throw new Exception("Su cuenta se encuentra BLOQUEADA. Contacte al administrador.");
                }
                
                if (pass.equals(passDB)) {
                    String sqlReset = "UPDATE Usuarios SET intentos_fallidos = 0 WHERE username = ?";
                    try (PreparedStatement psReset = con.prepareStatement(sqlReset)) {
                        psReset.setString(1, user);
                        psReset.executeUpdate();
                    }
                    
                    usu = new Usuario();
                    usu.setUsername(rs.getString("username"));
                    usu.setRol(rs.getString("rol"));
                    usu.setEstado(estadoDB);
                    return usu;
                    
                } else {
                    intentosDB++;
                    
                    if (intentosDB >= 3) {
                        String sqlBloquear = "UPDATE Usuarios SET intentos_fallidos = ?, estado = 'BLOQUEADO' WHERE username = ?";
                        try (PreparedStatement psBloq = con.prepareStatement(sqlBloquear)) {
                            psBloq.setInt(1, intentosDB);
                            psBloq.setString(2, user);
                            psBloq.executeUpdate();
                        }
                        throw new Exception("Ha superado los 3 intentos. Su cuenta ha sido bloqueada permanentemente.");
                    } else {
                        String sqlIntento = "UPDATE Usuarios SET intentos_fallidos = ? WHERE username = ?";
                        try (PreparedStatement psIntento = con.prepareStatement(sqlIntento)) {
                            psIntento.setInt(1, intentosDB);
                            psIntento.setString(2, user);
                            psIntento.executeUpdate();
                        }
                        throw new Exception("Contraseña incorrecta. Intento " + intentosDB + " de 3.");
                    }
                }
            } else {
                throw new Exception("El usuario ingresado no existe en el sistema.");
            }
        }
    }
}