/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao.impl;

/**
 *
 * @author Andree
 */







import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import modelo.DatabaseConnection;
import modelo.DetallePedido;
import modelo.Pedido;
import modelo.dao.PedidoDao;

public class PedidoDaoImpl implements PedidoDao {

    @Override
    public Pedido registrarPedido(Pedido pedido, List<DetallePedido> detalles) {
        String sqlPedido = "INSERT INTO pedido(" +
                "numero_pedido, fecha_pedido, fecha_entrega, " +
                "id_delevery, id_cliente, id_usuario, observacion, " +
                "subtotal, igv, total) " +
                "VALUES(?,?,?,?,?,?,?,?,?,?) RETURNING id_pedido";

        String sqlDetalle = "INSERT INTO detalle_pedido(" +
                "id_pedido, id_producto, precio_unitario, cantidad, precio_total) " +
                "VALUES(?,?,?,?,?)";

        Connection cn = null;
        PreparedStatement psPedido = null;
        PreparedStatement psDetalle = null;
        ResultSet rs = null;

        try {
            cn = DatabaseConnection.connect();
            cn.setAutoCommit(false);

            psPedido = cn.prepareStatement(sqlPedido);
            psPedido.setString(1, pedido.getNumero_pedido());
            psPedido.setTimestamp(2, new java.sql.Timestamp(pedido.getFecha_pedido().getTime()));
            psPedido.setTimestamp(3, new java.sql.Timestamp(pedido.getFecha_entrega().getTime()));
            psPedido.setInt(4, pedido.getId_delevery());
            psPedido.setInt(5, pedido.getId_cliente());
            psPedido.setInt(6, pedido.getId_usuario());
            psPedido.setString(7, pedido.getObservacion());
            psPedido.setDouble(8, pedido.getSubtotal());
            psPedido.setDouble(9, pedido.getIgv());
            psPedido.setDouble(10, pedido.getTotal());

            rs = psPedido.executeQuery();
            if (rs.next()) {
                int idPedidoGenerado = rs.getInt(1);
                pedido.setId_pedido(idPedidoGenerado);

                psDetalle = cn.prepareStatement(sqlDetalle);
                for (DetallePedido d : detalles) {
                    psDetalle.setInt(1, idPedidoGenerado);
                    psDetalle.setInt(2, d.getId_producto());
                    psDetalle.setDouble(3, d.getPrecio_unitario());
                    psDetalle.setInt(4, d.getCantidad());
                    psDetalle.setDouble(5, d.getPrecio_total());
                    psDetalle.addBatch();
                }
                psDetalle.executeBatch();
            }

            cn.commit();
            return pedido;

        } catch (SQLException e) {
            if (cn != null) {
                try {
                    cn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return null;
        } finally {
            try {
                if (rs != null) rs.close();
                if (psDetalle != null) psDetalle.close();
                if (psPedido != null) psPedido.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public List<Pedido> listarPorDniCliente(String dni) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "INNER JOIN cliente c ON p.id_cliente = c.id_cliente " +
                     "WHERE c.dni = ?";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    @Override
    public List<Pedido> listarPorDniDelivery(String dni) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "INNER JOIN delevery d ON p.id_delevery = d.id_delevery " +
                     "WHERE d.dni = ?";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    @Override
    public boolean actualizarEntrega(Pedido pedido) {
        String sql = "UPDATE pedido " +
                     "SET fecha_entrega = ?, observacion = ? " +
                     "WHERE id_pedido = ?";

        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setTimestamp(1, new java.sql.Timestamp(pedido.getFecha_entrega().getTime()));
            ps.setString(2, pedido.getObservacion());
            ps.setInt(3, pedido.getId_pedido());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Pedido> listarPorNombreCliente(String nombre) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "INNER JOIN cliente c ON p.id_cliente = c.id_cliente " +
                     "WHERE LOWER(c.nombres) LIKE LOWER(?)";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    @Override
    public List<Pedido> listarPorApellidoCliente(String apellido) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "INNER JOIN cliente c ON p.id_cliente = c.id_cliente " +
                     "WHERE LOWER(c.apellidos) LIKE LOWER(?)";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, "%" + apellido + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    @Override
    public List<Pedido> listarPorRangoFechas(Date desde, Date hasta) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "WHERE p.fecha_pedido BETWEEN ? AND ?";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setTimestamp(1, new java.sql.Timestamp(desde.getTime()));
            ps.setTimestamp(2, new java.sql.Timestamp(hasta.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
        
    }
      @Override
    public List<Pedido> listarEntregadosPorIdDelivery(int idDelivery) {
        String sql = "SELECT p.id_pedido, p.numero_pedido, p.fecha_pedido, p.fecha_entrega, " +
                     "p.id_delevery, p.id_cliente, p.id_usuario, p.observacion, " +
                     "p.subtotal, p.igv, p.total " +
                     "FROM pedido p " +
                     "WHERE p.id_delevery = ? AND p.fecha_entrega IS NOT NULL";

        java.util.List<Pedido> pedidos = new java.util.ArrayList<>();
        try (Connection cn = DatabaseConnection.connect();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idDelivery);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = mapPedido(rs);
                    pedidos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    // Método auxiliar
    private Pedido mapPedido(ResultSet rs) throws SQLException {
        Pedido p = new Pedido();
        p.setId_pedido(rs.getInt("id_pedido"));
        p.setNumero_pedido(rs.getString("numero_pedido"));
        p.setFecha_pedido(rs.getTimestamp("fecha_pedido"));
        p.setFecha_entrega(rs.getTimestamp("fecha_entrega"));
        p.setId_delevery(rs.getInt("id_delevery"));
        p.setId_cliente(rs.getInt("id_cliente"));
        p.setId_usuario(rs.getInt("id_usuario"));
        p.setObservacion(rs.getString("observacion"));
        p.setSubtotal(rs.getDouble("subtotal"));
        p.setIgv(rs.getDouble("igv"));
        p.setTotal(rs.getDouble("total"));
        return p;
    }
}