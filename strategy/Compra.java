/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

/**
 *
 * @author Admin
 */
public class Compra {
    private MetodoPago metodo;

    public Compra() {
    }
    

    public Compra(MetodoPago pago) {
        this.metodo = pago;
    }
    
    public void realizarPago(double monto){
        metodo.pagar(monto);
    }
    
    public void setMetodoPago(MetodoPago pago){
        this.metodo=metodo;
    }
}
