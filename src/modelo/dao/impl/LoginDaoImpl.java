package modelo.dao.impl;
 
 import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import modelo.DatabaseConnection;
import modelo.Usuario;
import modelo.dao.LoginDao;

public class LoginDaoImpl implements  LoginDao {

    private Connection conn;

    public LoginDaoImpl() {
        this.conn = DatabaseConnection.connect();
    }

    @Override
    public boolean session(String usuario, String clave) {
       String sql = "SELECT * FROM usuario  WHERE correo = ? AND clave= ? ";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario);
             pstmt.setString(2, clave);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                     Usuario u=new Usuario();
                     u.setIdUsuario(rs.getInt("id_usuario"));
                      u.setCorreo(rs.getString("correo"));
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; }
}
