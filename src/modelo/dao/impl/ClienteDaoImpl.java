package modelo.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import modelo.Cliente;
import modelo.DatabaseConnection;
import modelo.dao.ClienteDao;

public class ClienteDaoImpl implements ClienteDao{
    private Connection conn;

    public ClienteDaoImpl() {
        this.conn = DatabaseConnection.connect();
    }

    @Override
    public Cliente registrarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombres, apellidos, dni, correo, direccion, distrito, celular) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, cliente.getNombres());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getDni());
            pstmt.setString(4, cliente.getCorreo());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.setString(6, cliente.getDistrito());
            pstmt.setString(7, cliente.getCelular());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                return null;
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    cliente.setIdCliente(id);
                    return cliente;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Cliente buscarCliente(String dni) {
        String sql = "SELECT * FROM cliente WHERE dni = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("id_cliente"));
                    cliente.setNombres(rs.getString("nombres"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setDni(rs.getString("dni"));
                    cliente.setCorreo(rs.getString("correo"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setDistrito(rs.getString("distrito"));
                    cliente.setCelular(rs.getString("celular"));
                    return cliente;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public Cliente buscarClienteId(int id) {
        String sql = "SELECT * FROM cliente WHERE id_cliente = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("id_cliente"));
                    cliente.setNombres(rs.getString("nombres"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setDni(rs.getString("dni"));
                    cliente.setCorreo(rs.getString("correo"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setDistrito(rs.getString("distrito"));
                    cliente.setCelular(rs.getString("celular"));
                    return cliente;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean editarCliente(Cliente cliente) {
        String sql = "UPDATE cliente SET nombres = ?, apellidos = ?, dni = ?, correo = ?, direccion = ?, distrito = ?, celular = ? WHERE id_cliente = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombres());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getDni());
            pstmt.setString(4, cliente.getCorreo());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.setString(6, cliente.getDistrito());
            pstmt.setString(7, cliente.getCelular());
            pstmt.setInt(8, cliente.getIdCliente());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminarCliente(int id) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
