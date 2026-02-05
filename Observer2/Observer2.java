/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Observer2;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Observer2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Producto producto=null;
       
        boolean continuar=true;
        do{
            System.out.println("==========Menu de Notificaciones==========");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Agregar cliente");
            System.out.println("3. Ver clientes notificados");
            System.out.println("Cualquier otro valor: salir");
            System.out.println("Ingrese su opcion");
            int op=sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    System.out.println("Ingrese el nombre del producto: ");
                    String nombre1=sc.nextLine();
                    producto= new Producto(nombre1);
                    break;
                case 2:
                    System.out.println("Ingrese el nombre del cliente: ");
                    String nombreCliente=sc.nextLine();
                    producto.agregarCliente(new Tienda(nombreCliente));
                    break;
                case 3:
                    producto.mostrarClientesNotificados();break;
                default:
                    System.out.println("Gracias por usar nuestro programa");break;
            }
            System.out.println("Desea realizar otra accion? Si/No");
            String opcion= sc.nextLine();
            if("no".equals(opcion) || "NO".equals(opcion) || "No".equals(opcion)){
               continuar=false;             
            }
        }while(continuar==true);
    }
    
}
