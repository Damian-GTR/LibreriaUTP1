package modelo.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import modelo.DatabaseConnection;
import modelo.Producto;
import modelo.dao.ProductoDao;

public class ProductoDaoImpl implements ProductoDao {

    private Connection conn;

    public ProductoDaoImpl() {
        this.conn = DatabaseConnection.connect();
    }

    @Override
    public Producto registrarProducto(Producto producto) {
        String sql = "INSERT INTO producto (nombre, precio, stock, id_categoria, color, dimensiones, num_serie, descripcion) "+
                " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getPrecio());
            pstmt.setInt(3, producto.getStock());
            pstmt.setInt(4, producto.getIdCategoria());
            pstmt.setString(5, producto.getColor());
            pstmt.setString(6, producto.getDimensiones());
            pstmt.setString(7, producto.getNum_serie());
            pstmt.setString(8, producto.getDescripcion());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                return null;
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    producto.setIdProducto(generatedKeys.getInt(1));
                    return producto;
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Producto buscarProducto(String nombre) {
        String sql = "SELECT * FROM producto WHERE upper(num_serie) = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre.toUpperCase());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Producto producto = new Producto();
                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setIdCategoria(rs.getInt("id_categoria"));
                    producto.setColor(rs.getString("color"));
                    producto.setDimensiones(rs.getString("dimensiones"));
                    producto.setNum_serie(rs.getString("num_serie"));
                    producto.setDescripcion(rs.getString("descripcion"));
                    return producto;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Producto buscarProductoId(int id) {
        String sql = "SELECT * FROM producto WHERE id_producto = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Producto producto = new Producto();
                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setIdCategoria(rs.getInt("id_categoria"));
                    producto.setColor(rs.getString("color"));
                    producto.setDimensiones(rs.getString("dimensiones"));
                    producto.setNum_serie(rs.getString("num_serie"));
                    producto.setDescripcion(rs.getString("descripcion"));
                    return producto;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean editarProducto(Producto producto) {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, id_categoria = ?, color = ?, "+
                "dimensiones = ?, num_serie = ?, descripcion = ? WHERE id_producto = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getPrecio());
            pstmt.setInt(3, producto.getStock());
            pstmt.setInt(4, producto.getIdCategoria());
            pstmt.setString(5, producto.getColor());
            pstmt.setString(6, producto.getDimensiones());
            pstmt.setString(7, producto.getNum_serie());
            pstmt.setString(8, producto.getDescripcion());
            pstmt.setInt(9, producto.getIdProducto());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminarProducto(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
