/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Tercer extends PersonajeDecorador{

    public Tercer(Personaje personaje) {
        super(personaje);
    }


    @Override
    public String getDescripcion() {
    return personaje.getDescripcion()+" // Glock 12 //";
    }

    @Override
    public int getDefensa() {
    return personaje.getDefensa()+25;
    }

    @Override
    public int getAtaque() {
    return personaje.getAtaque()+20;
    }

    @Override
    public int getVida() {
    return personaje.getVida()+100;
    }

    @Override
    public int getVelocidad() {
    return personaje.getVelocidad();
    }
    
}
