/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decoradorjuego;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Decoradorjuego {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);
        int opcion ;
        Personaje personaje = new PersonajeBase();
        
        
       do{        
            System.out.println("=========Call of Duty=========");
            System.out.println("1.Ghost ");
            System.out.println("2.Agregar Arma principal ");
            System.out.println("3.Agregar Blindaje  ");
            System.out.println("4.Agregar Arma Secundaria");
            System.out.println("5.Agregar Item de refuerzo ");
            System.out.println("6.Salir ");
            System.out.print("Ingrese una opcion : ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion ){
                case 1 : 
                    personaje = new PersonajeBase();
                    System.out.println(personaje.getDescripcion()); 
                    System.out.println("Estadisticas ");
                    System.out.println("Vida : "+personaje.getVida());
                    System.out.println("Velocidad: "+ personaje.getVelocidad());
                    System.out.println("Ataque : "+ personaje.getAtaque());
                    System.out.println("Defensa : "+personaje.getDefensa());
                    break;
                case 2 :
                    personaje = new Primer(personaje);
                    System.out.println(personaje.getDescripcion()); 
                    System.out.println("Primer objeto");
                     System.out.println("Estadisticas ");
                    System.out.println("Vida : "+personaje.getVida());
                    System.out.println("Velocidad: "+ personaje.getVelocidad());
                    System.out.println("Ataque : "+ personaje.getAtaque());
                    System.out.println("Defensa : "+personaje.getDefensa());
                    break;
                case 3 : 
                    personaje = new Segundo (personaje);
                     System.out.println(personaje.getDescripcion()); 
                    System.out.println("Segundo objeto");  
                    System.out.println("Estadisticas ");
                    System.out.println("Vida : "+personaje.getVida());
                    System.out.println("Velocidad: "+ personaje.getVelocidad());
                    System.out.println("Ataque : "+ personaje.getAtaque());
                    System.out.println("Defensa : "+personaje.getDefensa());
                    break;
                case 4 : 
                    personaje = new Tercer (personaje);
                     System.out.println(personaje.getDescripcion()); 
                     System.out.println("Tercer objeto"); 
                    System.out.println("Estadisticas ");
                    System.out.println("Vida : "+personaje.getVida());
                    System.out.println("Velocidad: "+ personaje.getVelocidad());
                    System.out.println("Ataque : "+ personaje.getAtaque());
                    System.out.println("Defensa : "+personaje.getDefensa());
                    break;
                case 5 : 
                    personaje = new Cuarto (personaje);
                     System.out.println(personaje.getDescripcion()); 
                      System.out.println("Cuarto objeto ");
                     System.out.println("Estadisticas ");
                    System.out.println("Vida : "+personaje.getVida());
                    System.out.println("Velocidad: "+ personaje.getVelocidad());
                    System.out.println("Ataque : "+ personaje.getAtaque());
                    System.out.println("Defensa : "+personaje.getDefensa());
                    break;
                case 6 : break;
                default : System.out.println("No existe esa opcion ");

            }
                     
    }while (opcion != 6);
        sc.close();  
    }
    }
    

