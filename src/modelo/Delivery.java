/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
 
public class Delivery {
   //INSERT INTO delevery (id_delevery,dni,nombres,apellidos) VALUES (1,'82815900','andree','lipa');
    
   private Integer id_delivery;
   private String dni;
   private String nombres;
   private String apellidos;

    public Integer getId_delivery() {
        return id_delivery;
    }

    public void setId_delivery(Integer id_delivery) {
        this.id_delivery = id_delivery;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Delivery() {
    }

    @Override
    public String toString() {
        return "Delivery{" + "id_delivery=" + id_delivery + ", dni=" + dni + ", nombres=" + nombres + ", apellidos=" + apellidos + '}';
    }
   
   
   
}
