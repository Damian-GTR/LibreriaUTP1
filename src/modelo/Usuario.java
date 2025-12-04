package modelo;

public class Usuario {
 // INSERT INTO usuario (id_usuario,correo,clave,estado) VALUES (1,'x@gmail.com','clave',1);
 private Integer idUsuario;
 private String correo;
 private String clave;
 private int estado;

    public Usuario() {
    }

    public Usuario(Integer idUsuario, String correo, String clave, int estado) {
        this.idUsuario = idUsuario;
        this.correo = correo;
        this.clave = clave;
        this.estado = estado;
    }

  
    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

      @Override
    public String toString() {
        return "Usuario{" + "idUsuario=" + idUsuario + ", correo=" + correo + ", clave=" + clave + ", estado=" + estado + '}';
    }
    
}
