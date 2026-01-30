/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adaper2;

/**
 *
 * @author Admin
 */
public class adapter2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Reproductor reproductor=new ReproductorAdapter(new ReproductorMP4());
        
        reproductor.Reproducir("Last Resort.mp4");
    }
    
}
