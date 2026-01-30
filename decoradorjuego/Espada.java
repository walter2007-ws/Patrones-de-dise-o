/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Espada extends PersonajeDecorador {

    public Espada(Personaje personaje) {
        super(personaje);
    }
    
    @Override
    public String getDescripcion() {
        return personaje.getDescripcion() + "10";
    }

    @Override
    public int getDefensa() {
        return personaje.getDefensa();
    }

    @Override
    public int getAtaque() {
        return 10+ personaje.getAtaque() ;
    }

    @Override
    public int getVida() {
        return personaje.getVida();
    }

    @Override
    public int getVelocidad() {
        return personaje.getVelocidad();
    }
    
}
