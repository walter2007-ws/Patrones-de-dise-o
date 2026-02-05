/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package strategy;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Strategy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ingrese el monto a pagar");
        double monto= sc.nextDouble();
        System.out.println("========Formas de Pago========");
        System.out.println("1. Tarjeta");
        System.out.println("2. PayPal");
        System.out.println("3. Banca Movil");
        System.out.println("Cualquier otro valor: salir");
        System.out.println("Ingrese su opcion");
        int op=sc.nextInt();
        switch(op){
            case 1:
                PagoTarjeta pagoTarjeta= new PagoTarjeta();
                Compra compra =new Compra(pagoTarjeta);
                compra.realizarPago(monto);
                break;
            case 2:
                PagoPayPal pagoPayPal= new PagoPayPal();
                Compra compra2 =new Compra(pagoPayPal);
                compra2.realizarPago(monto);
                break;
            case 3:
                PagoBancaMovil pagoBancaMovil= new PagoBancaMovil();
                Compra compra3 =new Compra(pagoBancaMovil);
                compra3.realizarPago(monto);
                break;
        }
        
        
    }
    
}
