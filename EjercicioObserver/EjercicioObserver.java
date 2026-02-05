/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjercicioObserver;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class EjercicioObserver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        DesastreNatural catastrofe= new DesastreNatural();
       
        boolean continuar=true;
        do{
            System.out.println("==========Menu de Notificaciones==========");
            System.out.println("1. Agregar Tipo de Desastre");
            System.out.println("2. Agregar Ciudad");
            System.out.println("3. Ver Ciudades Afectadas");
            System.out.println("Cualquier otro valor: salir");
            System.out.println("Ingrese su opcion");
            int op=sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    System.out.println("==========Menu de Notificaciones==========");
                    System.out.println("1. Tornado");
                    System.out.println("2. Incendio");
                    System.out.println("3. Inundacion");
                    System.out.println("Cualquier otro valor: Desastre no identificado");
                    System.out.println("Ingrese su opcion");
                    int op2=sc.nextInt();
                    sc.nextLine();
                    String nombre1=catastrofe.tipoDesastre(op);
                    catastrofe= new DesastreNatural(nombre1);
                    break;
                case 2:
                    System.out.println("Ingrese la ciudad afectada: ");
                    String nombreC=sc.nextLine();
                    catastrofe.agregarCiudad(new SistemaDeAlertas(nombreC));
                    break;
                case 3:
                    catastrofe.mostrarCiudadesAfectadas();break;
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
