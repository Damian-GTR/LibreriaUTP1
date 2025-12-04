package modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.List;

/**
 * Strategy para calcular subtotal, IGV y total de un pedido.
 */
public interface CalculoTotalStrategy {
    
    ResultadoCalculoTotales calcular(List<DetallePedido> detalles);
}