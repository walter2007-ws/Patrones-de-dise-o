/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adapter;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Adapter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        Pago pago=new PagoAdapter(new PagoEuro());
        System.out.println("Cuanto desea transferir?");
        double monto= sc.nextDouble();
        System.out.println("========Menu de Cambio de divisa=========");
        System.out.println("1. Euro");
        System.out.println("2. Peso Colombiano");
        System.out.println("3. Real");
        System.out.println("Cualquier valor. Salir");
        System.out.print("Ingrese una opcion: ");
        int op=sc.nextInt();
        pago.pagar(monto, op);
    }
    
}
