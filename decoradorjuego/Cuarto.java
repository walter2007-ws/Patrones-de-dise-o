/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Cuarto extends PersonajeDecorador{

    public Cuarto(Personaje personaje) {
        super(personaje);
    }

 

    @Override
    public String getDescripcion() {
    return personaje.getDescripcion()+"// Adrenalina //";
    }

    @Override
    public int getDefensa() {
    return personaje.getDefensa()+40;
    }

    @Override
    public int getAtaque() {
    return personaje.getAtaque();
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

