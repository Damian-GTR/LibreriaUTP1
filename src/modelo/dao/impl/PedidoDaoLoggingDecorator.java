/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao.impl;

import java.util.Date;
import java.util.List;
import modelo.DetallePedido;
import modelo.Pedido;
import modelo.dao.PedidoDao;

/**
 * Decorator para PedidoDao que agrega logs sin modificar PedidoDaoImpl.
 */
public class PedidoDaoLoggingDecorator implements PedidoDao {
    
    private final PedidoDao delegate;

    public PedidoDaoLoggingDecorator(PedidoDao delegate) {
        this.delegate = delegate;
    }

    @Override
    public Pedido registrarPedido(Pedido pedido, List<DetallePedido> detalles) {
        System.out.println("[LOG] Registrando pedido: " + pedido);
        Pedido resultado = delegate.registrarPedido(pedido, detalles);
        System.out.println("[LOG] Pedido registrado: " + resultado);
        return resultado;
    }

    @Override
    public List<Pedido> listarPorDniCliente(String dni) {
        System.out.println("[LOG] Buscando pedidos por DNI de cliente: " + dni);
        return delegate.listarPorDniCliente(dni);
    }

    @Override
    public List<Pedido> listarPorDniDelivery(String dni) {
        System.out.println("[LOG] Buscando pedidos por DNI de delivery: " + dni);
        return delegate.listarPorDniDelivery(dni);
    }

    @Override
    public boolean actualizarEntrega(Pedido pedido) {
        System.out.println("[LOG] Actualizando entrega para pedido: " + pedido.getId_pedido());
        boolean ok = delegate.actualizarEntrega(pedido);
        System.out.println("[LOG] Resultado actualización entrega: " + ok);
        return ok;
    }

    @Override
    public List<Pedido> listarPorNombreCliente(String nombre) {
        System.out.println("[LOG] Buscando pedidos por nombre de cliente: " + nombre);
        return delegate.listarPorNombreCliente(nombre);
    }

    @Override
    public List<Pedido> listarPorApellidoCliente(String apellido) {
        System.out.println("[LOG] Buscando pedidos por apellido de cliente: " + apellido);
        return delegate.listarPorApellidoCliente(apellido);
    }

    @Override
    public List<Pedido> listarPorRangoFechas(Date desde, Date hasta) {
        System.out.println("[LOG] Buscando pedidos por rango de fechas: " + desde + " - " + hasta);
        return delegate.listarPorRangoFechas(desde, hasta);
    }

    @Override
    public List<Pedido> listarEntregadosPorIdDelivery(int idDelivery) {
        System.out.println("[LOG] Buscando pedidos ENTREGADOS por idDelivery: " + idDelivery);
        return delegate.listarEntregadosPorIdDelivery(idDelivery);
    }
}
