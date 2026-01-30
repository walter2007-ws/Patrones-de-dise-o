/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite2;

/**
 *
 * @author Admin
 */
public class Empleado implements ComponenteEmpresa {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    @Override
    public void mostrar() {
        System.out.println("Empleado: " + nombre + " - Salario: $" + salario);
    }

    @Override
    public double getSalario() {
        return salario;
    }
}
