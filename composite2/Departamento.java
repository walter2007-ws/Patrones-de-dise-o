/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class Departamento implements ComponenteEmpresa {
    private String nombre;
    private List<ComponenteEmpresa> componentes = new ArrayList<>();

    public Departamento(String nombre) {
        this.nombre = nombre;
    }
    
    public void agregar(ComponenteEmpresa componente) {
        componentes.add(componente);
    }

    @Override
    public void mostrar() {
        System.out.println("Departamento: " + nombre);
        for (ComponenteEmpresa componente : componentes) {
            componente.mostrar();
        }
    }

    @Override
    public double getSalario() {
        double total = 0;
        for (ComponenteEmpresa componente : componentes) {
            total += componente.getSalario();
        }
        return total;
    }
}
