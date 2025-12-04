package modelo.dao;

import modelo.Cliente;

public interface ClienteDao {

    public Cliente registrarCliente(Cliente cliente);

    public Cliente buscarCliente(String dni);
    
    public Cliente buscarClienteId(int id);

    public boolean editarCliente(Cliente cliente);

    public boolean eliminarCliente(int id);
}
