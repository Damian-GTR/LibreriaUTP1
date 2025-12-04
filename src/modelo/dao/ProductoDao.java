package modelo.dao;

import modelo.Producto;

public interface ProductoDao {

    public Producto registrarProducto(Producto producto);

    public Producto buscarProducto(String nombre);

    public Producto buscarProductoId(int id);

    public boolean editarProducto(Producto producto);

    public boolean eliminarProducto(int id);
}
