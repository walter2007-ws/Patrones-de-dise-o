/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Segundo extends PersonajeDecorador{

    public Segundo(Personaje personaje) {
        super(personaje);
    }


    @Override
    public String getDescripcion() {
    return personaje.getDescripcion()+"// Chaleco Antibalas Lv.4 //";
    }

    @Override
    public int getDefensa() {
    return personaje.getDefensa();
    }

    @Override
    public int getAtaque() {
    return personaje.getAtaque()+45;
    }

    @Override
    public int getVida() {
    return personaje.getVida();
    }

    @Override
    public int getVelocidad() {
   return personaje.getVelocidad()+25;
    }
}
