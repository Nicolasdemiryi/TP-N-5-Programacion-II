/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio11;

/**
 *
 * @author user
 */
public class Ejercicio11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Artista a = new Artista("LFDAA", "Rock"); 
        Cancion c = new Cancion("La Pequeña Mamba", a); 
        Reproductor r = new Reproductor(); 
        r.reproducir(c);
    }
    
}
