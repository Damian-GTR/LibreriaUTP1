package modelo.dao;

import java.util.List;
import modelo.Delivery;

public interface DeliveryDao {
   List<Delivery> listaDelivery();
   
    // Para PedidosEntregados: buscar por nombre/apellido/dni
    List<Delivery> buscarPorNombreApellidoDni(String filtro);
}
