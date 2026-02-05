/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package observer;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Observer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Canal canal =new Canal();
        boolean continuar=true;
        String titulo=" ";
        do{
            System.out.println("==========Canal Youtube=========");
            System.out.println("1. Suscribirse");
            System.out.println("2. Subir un video");
            System.out.println("3. Ver Notificaciones");
            System.out.println("Cualquier otro valor: salir");
            System.out.print("Ingrese una opcion: ");
            int op=sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    System.out.println("Ingrese el nombre: ");
                    String nombre= sc.nextLine();
                    canal.suscribir(new Usuario(nombre)); break;
                case 2:
                    System.out.println("Ingrese el titulo del video");
                    titulo= sc.nextLine();
                    canal.subir(titulo); break;
                case 3:
                    canal.notificar(titulo);
                    break;
                default:
                    System.out.println("Gracias por usar nuestro programa");
                    break;
            }
            System.out.println("Desea realisar otra actividad?  si / no");
            String opcion= sc.nextLine();
            if("no".equals(opcion) || "NO".equals(opcion) || "No".equals(opcion)){
               continuar=false;             
            }
        }while(continuar!=false);
    }
    
}
