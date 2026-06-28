package dao;

import config.ConexionDB;
import modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // RF14: Insertar producto (INSERT INTO)
    public boolean registrar(Producto pro) {
        String sql = "INSERT INTO Producto (codigo, nombre, precioCompra, precioVenta, stockActual, proveedor_ruc) VALUES (?,?,?,?,?,?)";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pro.getCodigo());
            ps.setString(2, pro.getNombre());
            ps.setDouble(3, pro.getPrecioCompra());
            ps.setDouble(4, pro.getPrecioVenta());
            ps.setInt(5, pro.getStockActual());
            ps.setString(6, pro.getProveedorRuc());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }

    // RF21: Extraer todos los productos para la JTable (SELECT)
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Producto";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto pro = new Producto();
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStockActual(rs.getInt("stockActual"));
                pro.setProveedorRuc(rs.getString("proveedor_ruc"));
                lista.add(pro);
            }
        } catch (Exception e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // RF22: Búsqueda exacta por código
    public Producto buscarPorCodigo(String codigo) {
        Producto pro = null;
        String sql = "SELECT * FROM Producto WHERE codigo = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pro = new Producto();
                    pro.setCodigo(rs.getString("codigo"));
                    pro.setNombre(rs.getString("nombre"));
                    pro.setPrecioCompra(rs.getDouble("precioCompra"));
                    pro.setPrecioVenta(rs.getDouble("precioVenta"));
                    pro.setStockActual(rs.getInt("stockActual"));
                    pro.setProveedorRuc(rs.getString("proveedor_ruc"));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al buscar: " + e.getMessage());
        }
        return pro;
    }

    // RF18: Actualizar producto existente (UPDATE)
    public boolean actualizar(Producto pro) {
        String sql = "UPDATE Producto SET nombre=?, precioCompra=?, precioVenta=?, stockActual=?, proveedor_ruc=? WHERE codigo=?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pro.getNombre());
            ps.setDouble(2, pro.getPrecioCompra());
            ps.setDouble(3, pro.getPrecioVenta());
            ps.setInt(4, pro.getStockActual());
            ps.setString(5, pro.getProveedorRuc());
            ps.setString(6, pro.getCodigo());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // RF20: Eliminar producto (DELETE)
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM Producto WHERE codigo = ?";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.execute();
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar (Excepción SQL controlada): " + e.getMessage());
            return false;
        }
    }
}