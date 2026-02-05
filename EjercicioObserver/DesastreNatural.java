/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioObserver;
import java.util.*;
/**
 *
 * @author Admin
 */
public class DesastreNatural {
    private String desastre;
    private List<Ciudad> ciudades=new ArrayList<>();

    public DesastreNatural() {
    }

    public DesastreNatural(String desastre) {
        this.desastre = desastre;
    }
    
    public String tipoDesastre(int op){
        switch(op){
            case 1:
                desastre="Tornado";
                break;
            case 2:
                desastre="Incendio";
                break;
            case 3:
                desastre="Inundacion";
                break;
            default:
                System.out.println("Desastre no identificado");
        }
        return desastre;
    }
    
    public void agregarCiudad(Ciudad ciudad){
        ciudades.add(ciudad);
    }
    
    public void notificar(String mensaje){
        for (Ciudad e: ciudades){
            e.actualizar(mensaje);
        }
    }
    
    public void mostrarCiudadesAfectadas(){
        System.out.println("Desastre: " + desastre );
        System.out.println("Ciudades Afectadas: ");
        for (Ciudad e: ciudades){
            System.out.println("-"+e.getCiudad());
        }
    }
}
