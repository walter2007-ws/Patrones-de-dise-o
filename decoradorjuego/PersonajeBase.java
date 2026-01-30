/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class PersonajeBase implements Personaje {

    @Override
    public String getDescripcion() {
    return "Ghost ";
    }

    @Override
    public int getDefensa() {
    return 68;
    }

    @Override
    public int getAtaque() {
    return 100;
    }

    @Override
    public int getVida() {
    return 2000;
    }

    @Override
    public int getVelocidad() {
    return 65;
    }
    
}
