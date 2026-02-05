/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciostrategy;

/**
 *
 * @author Admin
 */
public class EnvioEstandar implements Envio {
    @Override
    public double costo(double distancia, double peso) {
        return (distancia*0.5)+(peso*2);
    }
}
