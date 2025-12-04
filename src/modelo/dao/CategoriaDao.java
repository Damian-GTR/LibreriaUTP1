package modelo.dao;

import java.util.List;
import modelo.Categoria;

public interface CategoriaDao {

    public Categoria registrarCategoria(Categoria categoria);

    public Categoria buscarCategoria(String nombre);
    
    public Categoria buscarCategoriaId(int id);

    public List<Categoria> listarCategorias();

    public boolean editarCategoria(Categoria categoria);

    public boolean eliminarCategoria(int id);
}
