/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioObserver;

/**
 *
 * @author Admin
 */
public class SistemaDeAlertas implements Ciudad{
    private String nombre;

    public SistemaDeAlertas(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void actualizar(String mensaje) {
        System.out.println("En la ciudad "+ nombre + " se esta desarrollando un/una: " + mensaje);
    }

    @Override
    public String getCiudad() {
        return nombre;
    }
    
    
}
