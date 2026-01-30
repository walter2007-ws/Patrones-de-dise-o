/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adaper2;

/**
 *
 * @author Admin
 */
public class ReproductorAdapter implements Reproductor{
    private ReproductorMP4 mp4;

    public ReproductorAdapter(ReproductorMP4 mp4) {
        this.mp4 = mp4;
    }

    @Override
    public void Reproducir(String archivo) {
        mp4.playMp4(archivo);
    }
    
}
