package modelo.dao.impl;
 


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.DatabaseConnection;
import modelo.Delivery;
import modelo.dao.DeliveryDao;

public class DeliveryDaoImpl implements DeliveryDao {

    private Connection conn;

    public DeliveryDaoImpl() {
        this.conn = DatabaseConnection.connect();
    }

    @Override
    public List<Delivery> listaDelivery() {
        List<Delivery> lista = new ArrayList<>();
        String sql = "SELECT * FROM delevery";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Delivery d = new Delivery();
                d.setId_delivery(rs.getInt("id_delevery"));
                d.setDni(rs.getString("dni"));
                d.setNombres(rs.getString("nombres"));
                d.setApellidos(rs.getString("apellidos"));
                lista.add(d);
            }
            return lista;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Delivery> buscarPorNombreApellidoDni(String filtro) {
        List<Delivery> lista = new ArrayList<>();
        String sql = "SELECT * FROM delevery " +
                     "WHERE LOWER(nombres) LIKE LOWER(?) " +
                     "   OR LOWER(apellidos) LIKE LOWER(?) " +
                     "   OR dni LIKE ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + filtro + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Delivery d = new Delivery();
                    d.setId_delivery(rs.getInt("id_delevery"));
                    d.setDni(rs.getString("dni"));
                    d.setNombres(rs.getString("nombres"));
                    d.setApellidos(rs.getString("apellidos"));
                    lista.add(d);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}