/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author Admin
 */
public class Leche extends BebidaDecorador {

    public Leche(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescripcion() {
    return bebida.getDescripcion() + "Con leche ";
    }

    @Override
    public double getCosto() {
    return bebida.getCosto() + 0.50;
    }
    
}
