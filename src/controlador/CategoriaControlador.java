package controlador;

import javax.swing.JOptionPane;
import modelo.Categoria;
import modelo.dao.CategoriaDao;
import modelo.dao.impl.CategoriaDaoImpl;

public class CategoriaControlador {

    private CategoriaDao categoriaDao;

    public CategoriaControlador() {
        categoriaDao = new CategoriaDaoImpl();
    }

    public Categoria buscar(String nombre) {
        Categoria categoria;
        if (nombre != null && nombre.length() > 0) {
            categoria = categoriaDao.buscarCategoria(nombre);
            if (categoria == null) {
                JOptionPane.showMessageDialog(null, "Categoria no encontrada");
            } else {
                JOptionPane.showMessageDialog(null, "Categoria encontrada");
            }
            return categoria;
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese un nombre a buscar");
            return null;
        }
    }
    
    public Categoria buscarId(int id) {
        Categoria categoria;
        if (id > 0) {
            categoria = categoriaDao.buscarCategoriaId(id);
            return categoria;
        } else {
            return null;
        }
    }

    public Categoria registrar(Categoria categoria) {
        if (categoria != null && categoria.getNombre().length() != 0
                && categoria.getDescripcion().length() != 0) {
            categoria = categoriaDao.registrarCategoria(categoria);
            if (categoria == null) {
                JOptionPane.showMessageDialog(null, "Error al registrar la categoria");
            } else {
                if (categoria.getIdCategoria() > 0) {
                    JOptionPane.showMessageDialog(null, "Registro exitoso");
                }
            }
            return categoria;
        } else {
            JOptionPane.showMessageDialog(null, "Completa todos los campos");
            return null;
        }
    }

    public boolean modificar(Categoria categoria) {
        boolean modificado = false;

        if (categoria != null && categoria.getIdCategoria() > 0) {
            if (categoria.getNombre().length() != 0
                    && categoria.getDescripcion().length() != 0) {

                modificado = categoriaDao.editarCategoria(categoria);
                if (modificado == false) {
                    JOptionPane.showMessageDialog(null, "Error al modificar la categoria");
                } else {
                    JOptionPane.showMessageDialog(null, "Modificación exitosa");
                }
                return modificado;
            } else {
                JOptionPane.showMessageDialog(null, "Completa todos los campos");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Busque una categoría existente");
        }

        return modificado;
    }

    public boolean eliminar(Categoria categoria) {
        boolean eliminado = false;
        if (categoria != null && categoria.getIdCategoria() > 0) {
            Categoria categoriaEliminar = this.buscarId(categoria.getIdCategoria());
            
            if(categoriaEliminar == null){
                JOptionPane.showMessageDialog(null, "Categoria no encontrada");
                return eliminado;
            }
            int opcion = JOptionPane.showConfirmDialog(null, "¿Quieres eliminar la categoria "+
                    categoriaEliminar.getNombre()+"?", "Confirmación", JOptionPane.YES_NO_OPTION);
            
            if (opcion == JOptionPane.YES_OPTION) {
                eliminado = categoriaDao.eliminarCategoria(categoriaEliminar.getIdCategoria());
                if (eliminado == false) {
                    JOptionPane.showMessageDialog(null, "Error al eliminar la categoria");
                } else {
                    JOptionPane.showMessageDialog(null, "Eliminación exitosa");
                }
            }
            return eliminado;
        } else {
            JOptionPane.showMessageDialog(null, "Busque una categoría a eliminar");
        }
        return eliminado;
    }

}
