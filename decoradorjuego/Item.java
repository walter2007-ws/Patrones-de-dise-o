/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author Admin
 */
public class Item extends PersonajeDecorador{
    
   public Item(Personaje personaje) {
        super(personaje);
    }
    
    @Override
    public String getDescripcion() {
        return personaje.getDescripcion();
    }
    

    @Override
    public int getDefensa() {
        return personaje.getDefensa();
    }

    @Override
    public int getAtaque() {
        return 10+ personaje.getAtaque();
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
