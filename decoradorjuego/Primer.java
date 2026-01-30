/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Primer extends PersonajeDecorador {

    public Primer(Personaje personaje) {
        super(personaje);
    }

    @Override
    public String getDescripcion() {
    return personaje.getDescripcion()+"//Scar-L//";
    }

    @Override
    public int getDefensa() {
    return personaje.getDefensa()+10;
    }

    @Override
    public int getAtaque() {
    return personaje.getAtaque();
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
