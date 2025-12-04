/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.dao.CategoriaDao;

import modelo.dao.DeliveryDao;
import modelo.dao.PedidoDao;
import modelo.dao.ProductoDao;
import modelo.dao.impl.CategoriaDaoImpl;

import modelo.dao.impl.DeliveryDaoImpl;
import modelo.dao.impl.PedidoDaoImpl;
import modelo.dao.impl.PedidoDaoLoggingDecorator;
import modelo.dao.impl.ProductoDaoImpl;


/**
 * Simple Factory / Factory Method para crear controladores
 * centralizando la creación de sus dependencias (DAOs).
 */
public class ControladorFactory {
    
    public static ProductoControlador crearProductoControlador() {
        ProductoDao productoDao = new ProductoDaoImpl();
        CategoriaDao categoriaDao = new CategoriaDaoImpl();
        return new ProductoControlador(productoDao, categoriaDao);
    }
    
    public static PedidoControlador crearPedidoControlador() {
        PedidoDao pedidoDaoReal = new PedidoDaoImpl();
        PedidoDao pedidoDaoConLog = new PedidoDaoLoggingDecorator(pedidoDaoReal);
        return new PedidoControlador(pedidoDaoConLog);
    }
    
    public static DeliveryControlador crearDeliveryControlador() {
        DeliveryDao deliveryDao = new DeliveryDaoImpl();
        return new DeliveryControlador(deliveryDao);
    }
    
   public static ClienteControlador crearClienteControlador() {
    // ClienteDao clienteDao = new ClienteDaoImpl();   // ya no lo necesitas aquí
    return new ClienteControlador();
}

public static CategoriaControlador crearCategoriaControlador() {
    // CategoriaDao categoriaDao = new CategoriaDaoImpl();
    return new CategoriaControlador();
}
}
