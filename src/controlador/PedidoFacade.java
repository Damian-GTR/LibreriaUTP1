/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.Date;
import java.util.List;
import modelo.DetallePedido;
import modelo.Pedido;

/**
 * Facade que centraliza las operaciones relacionadas con Pedido.
 * Las vistas solo necesitan hablar con esta clase en lugar de múltiples métodos
 * del controlador/DAO.
 */
public class PedidoFacade {
    
    private final PedidoControlador pedidoControlador;

    public PedidoFacade() {
        this.pedidoControlador = new PedidoControlador();
    }

    // ==== Operaciones de registro ====

    public Pedido registrarPedido(Pedido pedido, List<DetallePedido> detalles) {
        return pedidoControlador.registrar(pedido, detalles);
    }

    // ==== Búsquedas por cliente/delivery ====

    public List<Pedido> buscarPedidosPorDniCliente(String dni) {
        return pedidoControlador.buscarPedidosPorDniCliente(dni);
    }

    public List<Pedido> buscarPedidosPorDniDelivery(String dni) {
        return pedidoControlador.buscarPedidosPorDniDelivery(dni);
    }

    // ==== Búsquedas para BusquedaPedido ====

    public List<Pedido> buscarPorNombreCliente(String nombre) {
        return pedidoControlador.buscarPorNombreCliente(nombre);
    }

    public List<Pedido> buscarPorApellidoCliente(String apellido) {
        return pedidoControlador.buscarPorApellidoCliente(apellido);
    }

    public List<Pedido> buscarPorRangoFechas(Date desde, Date hasta) {
        return pedidoControlador.buscarPorRangoFechas(desde, hasta);
    }

    // ==== Actualizar entrega de pedido ====

    public boolean actualizarEntrega(Pedido pedido) {
        return pedidoControlador.actualizarEntrega(pedido);
    }
}
