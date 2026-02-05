/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy2;

/**
 *
 * @author Admin
 */
public class Venta {
    private Descuento descuento;

    public Venta(Descuento descuento) {
        this.descuento = descuento;
    }
    
    public void setdescuento(Descuento descuento){
        this.descuento = descuento;
    }
    public double calcularTotal(double precio){
        return precio-(descuento.descuento(precio));
    }
}
