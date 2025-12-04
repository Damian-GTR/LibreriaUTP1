/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo.dao;

/**
 *
 * @author Andree
 */


import java.util.List;
import modelo.DetallePedido;
import modelo.Pedido;
import java.util.Date;

public interface PedidoDao {

    Pedido registrarPedido(Pedido pedido, List<DetallePedido> detalles);

    // Nuevos métodos para RegistroEntregaPedido
    List<Pedido> listarPorDniCliente(String dni);

    List<Pedido> listarPorDniDelivery(String dni);

    boolean actualizarEntrega(Pedido pedido);
    
     // Para BusquedaPedido
    List<Pedido> listarPorNombreCliente(String nombre);

    List<Pedido> listarPorApellidoCliente(String apellido);

    List<Pedido> listarPorRangoFechas(Date desde, Date hasta);
    
        // Para PedidosEntregados
    java.util.List<Pedido> listarEntregadosPorIdDelivery(int idDelivery);
}
