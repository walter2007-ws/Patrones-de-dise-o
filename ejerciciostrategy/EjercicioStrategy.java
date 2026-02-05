/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciostrategy;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class EjercicioStrategy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Ingrese el peso del paquete a enviar: ");
        double peso=sc.nextDouble();
        System.out.print("Ingrese la distancia que recorrio el paquete: ");
        double distancia=sc.nextDouble();
        System.out.println("==========Tipo de envio=========");
        System.out.println("1. Envio estandar");
        System.out.println("2. Envio Express");
        System.out.println("3. Envio Nocturno");
        System.out.println("Cualquier otro valor: salir");
        System.out.println("Ingrese una opcion");
        int op=sc.nextInt();
        switch (op){
            case 1:
                Entrega entrega=new Entrega(new EnvioEstandar());
                double costo=entrega.calculoCosto(distancia, peso);
                System.out.println("Costo de envio: $" + costo);
                break;
            case 2:
                Entrega entrega2=new Entrega(new EnvioExpress());
                double costo2=entrega2.calculoCosto(distancia, peso);
                System.out.println("Costo de envio: $" + costo2);
                break;
            case 3:
                Entrega entrega3=new Entrega(new EnvioNocturno());
                double costo3=entrega3.calculoCosto(distancia, peso);
                System.out.println("Costo de envio: $" + costo3);
                break;
            default:
                System.out.println("Gracias por usar nuestro programa");
                break;
        }
        sc.close();
    }
}
