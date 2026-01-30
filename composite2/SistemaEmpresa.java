/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite2;

/**
 *
 * @author Admin
 */
public class SistemaEmpresa {

    public static void main(String[] args) {
        Empleado e1 = new Empleado("Juan", 2500);
        Empleado e2 = new Empleado("Maria", 3000);
        Empleado e3 = new Empleado("Carlos", 2800);
        Empleado e4 = new Empleado("Ana", 3500);
        
        Departamento ventas = new Departamento("Ventas");
        Departamento sistemas = new Departamento("Sistemas");
        
        ventas.agregar(e1);
        ventas.agregar(e2);
        
        sistemas.agregar(e3);
        sistemas.agregar(e4);
        
        Departamento empresa = new Departamento("MiEmpresa");
        empresa.agregar(ventas);
        empresa.agregar(sistemas);
        
        empresa.mostrar();
        System.out.println("\nSalario total: $" + empresa.getSalario());
    }
}
