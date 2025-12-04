/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Andree
 */




public class DetallePedido {

    private Integer id_detalle_pedido;
    private Integer id_pedido;
    private Integer id_producto;
    private Double precio_unitario;
    private Integer cantidad;
    private Double precio_total;

    public Integer getId_detalle_pedido() {
        return id_detalle_pedido;
    }

    public void setId_detalle_pedido(Integer id_detalle_pedido) {
        this.id_detalle_pedido = id_detalle_pedido;
    }

    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public Double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(Double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio_total() {
        return precio_total;
    }

    public void setPrecio_total(Double precio_total) {
        this.precio_total = precio_total;
    }

    @Override
    public String toString() {
        return "DetallePedido{" +
                "id_detalle_pedido=" + id_detalle_pedido +
                ", id_pedido=" + id_pedido +
                ", id_producto=" + id_producto +
                ", precio_unitario=" + precio_unitario +
                ", cantidad=" + cantidad +
                ", precio_total=" + precio_total +
                '}';
    }
}