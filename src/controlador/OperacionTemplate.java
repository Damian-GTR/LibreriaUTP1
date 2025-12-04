/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 * Template Method genérico para operaciones que siguen el flujo:
 * 1) validar entrada
 * 2) ejecutar operación principal
 * 3) post-procesar resultado
 */
public abstract class OperacionTemplate<T> {
    
    public final T ejecutar() {
        if (!validarEntrada()) {
            return null;
        }
        T resultado = ejecutarOperacion();
        postProcesar(resultado);
        return resultado;
    }
    
    protected abstract boolean validarEntrada();
    
    protected abstract T ejecutarOperacion();
    
    protected void postProcesar(T resultado) {
       
    }
}