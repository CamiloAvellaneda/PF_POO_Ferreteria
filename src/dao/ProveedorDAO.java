package dao;

import config.ConexionDB;
import modelo.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {

    // RF25: Insertar Proveedor
    public boolean registrar(Proveedor p) {
        String sql = "INSERT INTO Proveedores (ruc, razon_social, telefono, email) VALUES (?,?,?,?)";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getRuc());
            ps.setString(2, p.getRazonSocial());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmail());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al registrar proveedor: " + e.getMessage());
            return false;
        }
    }

    // RF28: Listar padrón completo
    public List<Proveedor> listar() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM Proveedores";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setRuc(rs.getString("ruc"));
                p.setRazonSocial(rs.getString("razon_social"));
                p.setTelefono(rs.getString("telefono"));
                p.setEmail(rs.getString("email"));
                lista.add(p);
            }
        } catch (Exception e) {
            System.err.println("Error al listar proveedores: " + e.getMessage());
        }
        return lista;
    }

    public Proveedor buscarPorRuc(String ruc) {
        Proveedor p = null;
        String sql = "SELECT * FROM Proveedores WHERE ruc = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ruc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Proveedor();
                    p.setRuc(rs.getString("ruc"));
                    p.setRazonSocial(rs.getString("razon_social"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setEmail(rs.getString("email"));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al buscar proveedor: " + e.getMessage());
        }
        return p;
    }

    // RF26: Modificar información de contacto
    public boolean actualizar(Proveedor p) {
        String sql = "UPDATE Proveedores SET razon_social=?, telefono=?, email=? WHERE ruc=?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getRazonSocial());
            ps.setString(2, p.getTelefono());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getRuc());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al actualizar proveedor: " + e.getMessage());
            return false;
        }
    }

    // RF27: Eliminar si no posee historial / productos vinculados (Restricción por FK de base de datos)
    public boolean eliminar(String ruc) {
        String sql = "DELETE FROM Proveedores WHERE ruc = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ruc);
            ps.execute();
            return true;
        } catch (Exception e) {
            // Captura controlada de la excepción SQL de integridad referencial
            System.err.println("Excepción de integridad referencial controlada: " + e.getMessage());
            return false;
        }
    }
}