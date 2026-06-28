package dao;

import config.ConexionDB;
import modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // RF30: Registrar ficha de cliente frecuente
    public boolean registrar(Cliente c) {
        String sql = "INSERT INTO Clientes (dni, nombre_completo, direccion) VALUES (?,?,?)";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getDni());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getDireccion());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al registrar cliente: " + e.getMessage());
            return false;
        }
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setDni(rs.getString("dni"));
                c.setNombreCompleto(rs.getString("nombre_completo"));
                c.setDireccion(rs.getString("direccion"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // RF32: Filtrar mediante coincidencia exacta
    public Cliente buscarPorDni(String dni) {
        Cliente cli = null;
        String sql = "SELECT * FROM Clientes WHERE dni = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cli = new Cliente();
                    cli.setDni(rs.getString("dni"));
                    cli.setNombreCompleto(rs.getString("nombre_completo"));
                    cli.setDireccion(rs.getString("direccion"));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al buscar cliente: " + e.getMessage());
        }
        return cli;
    }

    // RF31: Actualización de domicilio o contacto
    public boolean actualizar(Cliente c) {
        String sql = "UPDATE Clientes SET nombre_completo=?, direccion=? WHERE dni=?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombreCompleto());
            ps.setString(2, c.getDireccion());
            ps.setString(3, c.getDni());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String dni) {
        String sql = "DELETE FROM Clientes WHERE dni = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }
}