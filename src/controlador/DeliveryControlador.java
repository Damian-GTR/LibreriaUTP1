/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.List;
import javax.swing.JOptionPane;
import modelo.Delivery;
import modelo.dao.DeliveryDao;
import modelo.dao.impl.DeliveryDaoImpl;

public class DeliveryControlador {
    
    private DeliveryDao deliveryDao;

    // Constructor por defecto (igual que antes, aplica DIP)
    public DeliveryControlador() {
        this(new DeliveryDaoImpl());
    }

    // Constructor con inyección de dependencia (DIP)
    public DeliveryControlador(DeliveryDao deliveryDao) {
        this.deliveryDao = deliveryDao;
    }
    
    public List<Delivery> getListaDelivery() {
        return deliveryDao.listaDelivery();
    }
     
    public List<Delivery> buscarPorNombreApellidoDni(String filtro) {
        if (!esFiltroValido(filtro)) {
            return java.util.Collections.emptyList();
        }
        return deliveryDao.buscarPorNombreApellidoDni(filtro.trim());
    }

    // ===== Método privado de validación (SRP) =====
    private boolean esFiltroValido(String filtro) {
        if (filtro == null || filtro.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese nombres, apellidos o DNI para buscar");
            return false;
        }
        return true;
    }
}