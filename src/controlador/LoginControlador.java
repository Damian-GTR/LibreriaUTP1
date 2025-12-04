package controlador;
 
 
import modelo.dao.LoginDao;
import modelo.dao.impl.LoginDaoImpl;
 

public class LoginControlador {

    private LoginDao logindao;

    public LoginControlador() {
       logindao = new LoginDaoImpl();
    }

    

  public boolean login(String usuario, String clave) {
    if (noVacio(usuario) && noVacio(clave)) {
        return logindao.session(usuario, clave);
    }
       
    return false; // Si la validación falla, devuelve false
}

private boolean noVacio(String str) {
    return str != null && !str.trim().isEmpty();
}

}
