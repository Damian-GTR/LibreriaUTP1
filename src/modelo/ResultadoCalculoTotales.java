/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Resultado del cálculo de totales de un pedido.
 */
public class ResultadoCalculoTotales {
    
    private final double subtotal;
    private final double igv;
    private final double total;

    public ResultadoCalculoTotales(double subtotal, double igv, double total) {
        this.subtotal = subtotal;
        this.igv = igv;
        this.total = total;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }
}
