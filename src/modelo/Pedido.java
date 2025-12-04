 package modelo;

import java.util.Date;

/**
 * @author xvlad
 */
public class Pedido {
    Integer id_pedido;
    String numero_pedido;
    Date fecha_pedido;
    Date fecha_entrega;
    Integer id_delevery;
    Integer id_cliente;
    Integer id_usuario;
    String observacion;
    Double subtotal;
    Double igv;
    Double total;

    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public String getNumero_pedido() {
        return numero_pedido;
    }

    public void setNumero_pedido(String numero_pedido) {
        this.numero_pedido = numero_pedido;
    }

    public Date getFecha_pedido() {
        return fecha_pedido;
    }

    public void setFecha_pedido(Date fecha_pedido) {
        this.fecha_pedido = fecha_pedido;
    }

    public Date getFecha_entrega() {
        return fecha_entrega;
    }

    public void setFecha_entrega(Date fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public Integer getId_delevery() {
        return id_delevery;
    }

    public void setId_delevery(Integer id_delevery) {
        this.id_delevery = id_delevery;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getIgv() {
        return igv;
    }

    public void setIgv(Double igv) {
        this.igv = igv;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id_pedido=" + id_pedido +
                ", numero_pedido='" + numero_pedido + '\'' +
                ", fecha_pedido=" + fecha_pedido +
                ", fecha_entrega=" + fecha_entrega +
                ", id_delevery=" + id_delevery +
                ", id_cliente=" + id_cliente +
                ", id_usuario=" + id_usuario +
                ", observacion='" + observacion + '\'' +
                ", subtotal=" + subtotal +
                ", igv=" + igv +
                ", total=" + total +
                '}';
    }
}
