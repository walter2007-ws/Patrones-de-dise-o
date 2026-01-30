/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author USER
 */
public class Crema extends BebidaDecorador {

    public Crema(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescripcion() {
      //  throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
   return bebida.getDescripcion() + "Con crema ";
    }

    @Override
    public double getCosto() {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    return bebida.getCosto() + 1 ;
    }
    
}
