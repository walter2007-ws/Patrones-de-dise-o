/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Strategy2;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Strategy2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Ingrese el precio a descontar: ");
        double precio=sc.nextDouble();
        System.out.println("===========Descuentos===========");
        System.out.println("1. Descuento normal");
        System.out.println("2. Descuento VIP");
        System.out.println("3. Descuento estudiantil");
        System.out.println("Cualquier otro valor: salir");
        System.out.print("Ingrese una opcion: ");
        int op=sc.nextInt();
        switch(op){
            case 1:
                DescuentoNormal normal=new DescuentoNormal();
                Venta venta= new Venta(normal);
                double fin =venta.calcularTotal(precio);
                System.out.println("Precio final "+ fin);
                break;
            case 2:
                DescuentoVIP vip=new DescuentoVIP();
                Venta venta2=new Venta(vip);
                double fin2= venta2.calcularTotal(precio);
                System.out.println("Precio final "+ fin2);
                break;
            case 3:
                DescuentoEstudiantil estudiantil = new DescuentoEstudiantil();
                Venta venta3=new Venta(estudiantil);
                double fin3= venta3.calcularTotal(precio);
                System.out.println("Precio final "+ fin3 );
                break;
            case 4:
                System.out.println("Gracias por usar nuestro programa");
                break;
        }
    }
    
}
