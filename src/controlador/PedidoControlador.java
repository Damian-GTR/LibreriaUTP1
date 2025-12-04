/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Andree
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.DetallePedido;
import modelo.Pedido;
import modelo.dao.PedidoDao;
import modelo.dao.impl.PedidoDaoImpl;
import modelo.dao.impl.PedidoDaoLoggingDecorator;

/**
 *
 * @author Andree
 */
public class PedidoControlador {

    private PedidoDao pedidoDao;

    // Constructor por defecto (usa Decorator)
    public PedidoControlador() {
        this(new PedidoDaoLoggingDecorator(new PedidoDaoImpl()));
    }

    // Constructor aplicando DIP
    public PedidoControlador(PedidoDao pedidoDao) {
        this.pedidoDao = pedidoDao;
    }

    // ==== Aquí aplicamos Template Method usando OperacionTemplate ====
    public Pedido registrar(Pedido pedido, List<DetallePedido> detalles) {
        OperacionTemplate<Pedido> operacion = new OperacionTemplate<Pedido>() {
            @Override
            protected boolean validarEntrada() {
                return esPedidoYDetallesValidos(pedido, detalles);
            }

            @Override
            protected Pedido ejecutarOperacion() {
                return pedidoDao.registrarPedido(pedido, detalles);
            }

            @Override
            protected void postProcesar(Pedido resultado) {
                if (resultado == null || resultado.getId_pedido() == null) {
                    JOptionPane.showMessageDialog(null, "Error al registrar el pedido");
                } else {
                    JOptionPane.showMessageDialog(null, "Pedido registrado correctamente");
                }
            }
        };
        return operacion.ejecutar();
    }

    public List<Pedido> buscarPedidosPorDniCliente(String dni) {
        if (!esDniValido(dni, "cliente")) {
            return Collections.emptyList();
        }
        return pedidoDao.listarPorDniCliente(dni.trim());
    }

    public List<Pedido> buscarPedidosPorDniDelivery(String dni) {
        if (!esDniValido(dni, "delivery")) {
            return Collections.emptyList();
        }
        return pedidoDao.listarPorDniDelivery(dni.trim());
    }

    public boolean actualizarEntrega(Pedido pedido) {
        if (!esPedidoValidoParaEntrega(pedido)) {
            return false;
        }

        boolean ok = pedidoDao.actualizarEntrega(pedido);
        if (ok) {
            JOptionPane.showMessageDialog(null, "Entrega actualizada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo actualizar la entrega");
        }
        return ok;
    }
    
    // Para BusquedaPedido
    public List<Pedido> buscarPorNombreCliente(String nombre) {
        if (!esTextoNoVacio(nombre, "Ingrese el nombre del cliente")) {
            return Collections.emptyList();
        }
        return pedidoDao.listarPorNombreCliente(nombre.trim());
    }

    public List<Pedido> buscarPorApellidoCliente(String apellido) {
        if (!esTextoNoVacio(apellido, "Ingrese el apellido del cliente")) {
            return Collections.emptyList();
        }
        return pedidoDao.listarPorApellidoCliente(apellido.trim());
    }

    public List<Pedido> buscarPorRangoFechas(Date desde, Date hasta) {
        if (!esRangoFechasValido(desde, hasta)) {
            return Collections.emptyList();
        }
        return pedidoDao.listarPorRangoFechas(desde, hasta);
    }
    
    // Para PedidosEntregados
    public List<Pedido> buscarPedidosEntregadosPorDelivery(int idDelivery) {
        if (!esIdDeliveryValido(idDelivery)) {
            return Collections.emptyList();
        }
        return pedidoDao.listarEntregadosPorIdDelivery(idDelivery);
    }

    // ===== Métodos privados de validación (SRP) =====

    private boolean esPedidoYDetallesValidos(Pedido pedido, List<DetallePedido> detalles) {
        if (pedido == null || detalles == null || detalles.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete los datos del pedido y agregue al menos un producto");
            return false;
        }
        return true;
    }

    private boolean esDniValido(String dni, String tipoPersona) {
        if (dni == null || dni.trim().isEmpty()) {
            if ("cliente".equalsIgnoreCase(tipoPersona)) {
                JOptionPane.showMessageDialog(null, "Ingrese un DNI de cliente");
            } else if ("delivery".equalsIgnoreCase(tipoPersona)) {
                JOptionPane.showMessageDialog(null, "Ingrese un DNI de delivery");
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese un DNI válido");
            }
            return false;
        }
        return true;
    }

    private boolean esPedidoValidoParaEntrega(Pedido pedido) {
        if (pedido == null || pedido.getId_pedido() == null) {
            JOptionPane.showMessageDialog(null, "Seleccione un pedido válido");
            return false;
        }
        if (pedido.getFecha_entrega() == null) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha de entrega");
            return false;
        }
        return true;
    }

    private boolean esTextoNoVacio(String texto, String mensajeError) {
        if (texto == null || texto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, mensajeError);
            return false;
        }
        return true;
    }

    private boolean esRangoFechasValido(Date desde, Date hasta) {
        if (desde == null || hasta == null) {
            JOptionPane.showMessageDialog(null, "Ingrese ambas fechas (desde y hasta)");
            return false;
        }
        if (desde.after(hasta)) {
            JOptionPane.showMessageDialog(null, "La fecha 'Desde' no puede ser mayor que 'Hasta'");
            return false;
        }
        return true;
    }

    private boolean esIdDeliveryValido(int idDelivery) {
        if (idDelivery <= 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un personal de delivery válido");
            return false;
        }
        return true;
    }
}