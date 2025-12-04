package controlador;

import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.dao.ClienteDao;
import modelo.dao.impl.ClienteDaoImpl;

public class ClienteControlador {

    private ClienteDao clienteDao;

    public ClienteControlador() {
        clienteDao = new ClienteDaoImpl();
    }

    public Cliente buscar(String dni) {
        Cliente cliente;
        if (dni != null && dni.length() == 8) {
            cliente = clienteDao.buscarCliente(dni);
            if (cliente == null) {
                JOptionPane.showMessageDialog(null, "Cliente no encontrado");
            } else {
                JOptionPane.showMessageDialog(null, "Cliente encontrado");
            }
            return cliente;
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese un DNI válido para buscar");
            return null;
        }
    }
    
    public Cliente buscarId(int id) {
        Cliente cliente;
        if (id > 0) {
            cliente = clienteDao.buscarClienteId(id);
            return cliente;
        } else {
            return null;
        }
    }
    

    public Cliente registrar(Cliente cliente) {
        if (cliente != null && cliente.getNombres().length() != 0
                && cliente.getApellidos().length() != 0
                && cliente.getDni().length() != 0
                && cliente.getCorreo().length() != 0
                && cliente.getDireccion().length() != 0
                && cliente.getDistrito().length() != 0
                && cliente.getCelular().length() != 0) {
            cliente = clienteDao.registrarCliente(cliente);
            if (cliente == null) {
                JOptionPane.showMessageDialog(null, "Error al registrar el cliente");
            } else {
                if (cliente.getIdCliente() > 0) {
                    JOptionPane.showMessageDialog(null, "Registro exitoso");
                }
            }
            return cliente;
        } else {
            JOptionPane.showMessageDialog(null, "Completa todos los campos");
            return null;
        }
    }

    public boolean modificar(Cliente cliente) {
        boolean modificado = false;

        if (cliente != null && cliente.getIdCliente() > 0) {
            if (cliente.getNombres().length() != 0
                    && cliente.getApellidos().length() != 0
                    && cliente.getDni().length() != 0
                    && cliente.getCorreo().length() != 0
                    && cliente.getDireccion().length() != 0
                    && cliente.getDistrito().length() != 0
                    && cliente.getCelular().length() != 0) {

                modificado = clienteDao.editarCliente(cliente);
                if (modificado == false) {
                    JOptionPane.showMessageDialog(null, "Error al modificar el cliente");
                } else {
                    JOptionPane.showMessageDialog(null, "Modificación exitosa");
                }
                return modificado;
            } else {
                JOptionPane.showMessageDialog(null, "Completa todos los campos");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Busque un cliente existente");
        }

        return modificado;
    }

    public boolean eliminar(Cliente cliente) {
        boolean eliminado = false;
        if (cliente != null && cliente.getIdCliente() > 0) {
            Cliente clienteEliminar = this.buscarId(cliente.getIdCliente());
            
            if(clienteEliminar == null){
                JOptionPane.showMessageDialog(null, "Cliente no encontrado");
                return eliminado;
            }
            
            int opcion = JOptionPane.showConfirmDialog(null, "¿Quieres eliminar el cliente con DNI "+
                    clienteEliminar.getDni()+"?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                eliminado = clienteDao.eliminarCliente(cliente.getIdCliente());
                if (eliminado == false) {
                    JOptionPane.showMessageDialog(null, "Error al eliminar el cliente");
                } else {
                    JOptionPane.showMessageDialog(null, "Eliminación exitosa");
                }
            }
            return eliminado;
        } else {
            JOptionPane.showMessageDialog(null, "Busque un cliente a eliminar");
        }
        return eliminado;
    }
}