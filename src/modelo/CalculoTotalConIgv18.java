/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


import java.util.List;

/**
 * Estrategia concreta que calcula el total con IGV de 18%.
 */
public class CalculoTotalConIgv18 implements CalculoTotalStrategy {
    
    private static final double TASA_IGV = 0.18;

    @Override
    public ResultadoCalculoTotales calcular(List<DetallePedido> detalles) {
        double subtotal = 0.0;
        if (detalles != null) {
            for (DetallePedido d : detalles) {
                if (d != null && d.getPrecio_total() != null) {
                    subtotal += d.getPrecio_total();
                }
            }
        }
        double igv = subtotal * TASA_IGV;
        double total = subtotal + igv;
        return new ResultadoCalculoTotales(subtotal, igv, total);
    }
}
