/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciostrategy;

/**
 *
 * @author Admin
 */
public class Entrega {
    private Envio envio;

    public Entrega(Envio envio) {
        this.envio = envio;
    }
    
    public void setEntrega(Envio envio){
        this.envio= envio;
    }
    
    public double calculoCosto(double distancia, double precio){
        return envio.costo(distancia, precio);
    }
}
