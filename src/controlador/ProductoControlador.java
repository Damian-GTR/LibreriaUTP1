package controlador;

import java.util.List;
import javax.swing.JOptionPane;
import modelo.Categoria;
import modelo.Producto;
import modelo.dao.CategoriaDao;
import modelo.dao.ProductoDao;
import modelo.dao.impl.CategoriaDaoImpl;
import modelo.dao.impl.ProductoDaoImpl;

public class ProductoControlador {

    private ProductoDao productoDao;
    private CategoriaDao categoriaDao;

    // Constructor por defecto (igual que antes, pero aplicando DIP)
    public ProductoControlador() {
        this(new ProductoDaoImpl(), new CategoriaDaoImpl());
    }

    // Constructor que recibe las dependencias (DIP)
    public ProductoControlador(ProductoDao productoDao, CategoriaDao categoriaDao) {
        this.productoDao = productoDao;
        this.categoriaDao = categoriaDao;
    }

    public Producto buscar(String nro_serie) {
        Producto producto;
        if (nro_serie != null && !nro_serie.isEmpty()) {
            producto = productoDao.buscarProducto(nro_serie);
            if (producto == null) {
                JOptionPane.showMessageDialog(null, "Producto no encontrado");
            } else {
                JOptionPane.showMessageDialog(null, "Producto encontrado");
            }
            return producto;
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese un nombre para buscar el producto");
            return null;
        }
    }

    public Producto buscarId(int id) {
        Producto producto;
        if (id > 0) {
            producto = productoDao.buscarProductoId(id);
            if (producto == null) {
                JOptionPane.showMessageDialog(null, "Producto no encontrado");
            }
            return producto;
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese un ID válido para buscar el producto");
            return null;
        }
    }

    public Producto registrar(Producto producto) {
        // Ahora la validación está separada en un método privado (SRP)
        if (!esProductoValidoParaRegistro(producto)) {
            return null;
        }

        producto = productoDao.registrarProducto(producto);
        if (producto == null) {
            JOptionPane.showMessageDialog(null, "Error al registrar el producto");
        } else {
            if (producto.getIdProducto() > 0) {
                JOptionPane.showMessageDialog(null, "Producto registrado exitosamente");
            }
        }
        return producto;
    }

    public boolean modificar(Producto producto) {
        boolean modificado = false;

        if (producto == null || producto.getIdProducto() <= 0) {
            JOptionPane.showMessageDialog(null, "Busque un producto existente para modificar");
            return false;
        }

        // Validación separada en un método privado (SRP)
        if (!esProductoValidoParaModificacion(producto)) {
            return false;
        }

        modificado = productoDao.editarProducto(producto);
        if (!modificado) {
            JOptionPane.showMessageDialog(null, "Error al modificar el producto");
        } else {
            JOptionPane.showMessageDialog(null, "Producto modificado exitosamente");
        }

        return modificado;
    }

    public boolean eliminar(Producto producto) {
        boolean eliminado = false;
        if (producto != null && producto.getIdProducto() > 0) {
            Producto productoEliminar = this.buscarId(producto.getIdProducto());
            if (productoEliminar == null) {
                JOptionPane.showMessageDialog(null, "Producto no encontrado");
                return eliminado;
            }
            int opcion = JOptionPane.showConfirmDialog(null, "¿Desea eliminar el producto con número de serie: "
                    + productoEliminar.getNum_serie() + "?", "Confirmación", JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                eliminado = productoDao.eliminarProducto(productoEliminar.getIdProducto());
                if (!eliminado) {
                    JOptionPane.showMessageDialog(null, "Error al eliminar el producto");
                } else {
                    JOptionPane.showMessageDialog(null, "Producto eliminado exitosamente");
                }
            }
            return eliminado;
        } else {
            JOptionPane.showMessageDialog(null, "Busque un producto para eliminar");
            return eliminado;
        }
    }

    public List<Categoria> listarCategoriasProducto() {
        List<Categoria> categorias = categoriaDao.listarCategorias();
        return categorias;
    }

    // ===== Métodos privados de validación (aplican SRP) =====

    private boolean esProductoValidoParaRegistro(Producto producto) {
        if (producto == null) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos de forma válida para registrar");
            return false;
        }

        if (producto.getNombre() == null || producto.getNombre().isEmpty()
                || producto.getPrecio() <= 0
                || producto.getStock() < 0
                || producto.getNum_serie() == null || producto.getNum_serie().isEmpty()
                || producto.getDescripcion() == null || producto.getDescripcion().isEmpty()
                || producto.getIdCategoria() <= 0
                || producto.getColor() == null || producto.getColor().isEmpty()
                || producto.getDimensiones() == null || producto.getDimensiones().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Complete todos los campos de forma válida para registrar");
            return false;
        }

        return true;
    }

    private boolean esProductoValidoParaModificacion(Producto producto) {
        if (producto == null) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos de forma válida para modificar");
            return false;
        }

        if (producto.getNombre() == null || producto.getNombre().isEmpty()
                || producto.getPrecio() <= 0
                || producto.getStock() < 0
                || producto.getNum_serie() == null || producto.getNum_serie().isEmpty()
                || producto.getDescripcion() == null || producto.getDescripcion().isEmpty()
                || producto.getIdCategoria() <= 0
                || producto.getColor() == null || producto.getColor().isEmpty()
                || producto.getDimensiones() == null || producto.getDimensiones().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Complete todos los campos de forma válida para modificar");
            return false;
        }

        return true;
    }
}