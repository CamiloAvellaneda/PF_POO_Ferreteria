package dao;

import config.ConexionDB;
import modelo.DetalleVenta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class VentaDAO {

    // RF33: Generar correlativo autoincremental único de Ticket
    public String generarNumeroTicket() {
        String ticket = "TK-000001";
        String sql = "SELECT MAX(numero_ticket) AS maximo FROM Ventas";
        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getString("maximo") != null) {
                String max = rs.getString("maximo");
                int numero = Integer.parseInt(max.replace("TK-", "")) + 1;
                ticket = String.format("TK-%06d", numero);
            }
        } catch (Exception e) {
            System.err.println("Error al generar correlativo: " + e.getMessage());
        }
        return ticket;
    }

    // RF38: Confirmar Pago aplicando transacciones ACID y salidas lógicas de stock
    public boolean procesarVentaCompleta(String ticket, String clienteDni, double total, double igv, List<DetalleVenta> carrito) {
        String sqlVenta = "INSERT INTO Ventas (numero_ticket, total_bruto, igv, cliente_dni) VALUES (?,?,?,?)";
        String sqlDetalle = "INSERT INTO DetalleVenta (numero_ticket, producto_codigo, cantidad, subtotal) VALUES (?,?,?,?)";
        String sqlStock = "UPDATE Producto SET stockActual = stockActual - ? WHERE codigo = ?";

        Connection con = null;
        try {
            con = ConexionDB.conectar();
            con.setAutoCommit(false); //

            // 1. Insertar Cabecera de Venta
            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta)) {
                psVenta.setString(1, ticket);
                psVenta.setDouble(2, total);
                psVenta.setDouble(3, igv);
                psVenta.setString(4, clienteDni.isEmpty() ? null : clienteDni);
                psVenta.executeUpdate();
            }

            // 2. Recorrer el carrito para Insertar Detalles y Descontar Stock
            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle);
                 PreparedStatement psStock = con.prepareStatement(sqlStock)) {
                
                for (DetalleVenta det : carrito) {
                    // Insertar Detalle
                    psDetalle.setString(1, ticket);
                    psDetalle.setString(2, det.getProductoCodigo());
                    psDetalle.setInt(3, det.getCantidad());
                    psDetalle.setDouble(4, det.getSubtotal());
                    psDetalle.executeUpdate();

                    // Descontar Stock (RF38)
                    psStock.setInt(1, det.getCantidad());
                    psStock.setString(2, det.getProductoCodigo());
                    psStock.executeUpdate();
                }
            }

            con.commit();
            return true;

        } catch (Exception e) {
            if (con != null) {
                try { con.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            }
            System.err.println("Transacción revertida de forma segura: " + e.getMessage());
            return false;
        } finally {
            if (con != null) { try { con.close(); } catch (Exception ex) { ex.printStackTrace(); } }
        }
    }
}