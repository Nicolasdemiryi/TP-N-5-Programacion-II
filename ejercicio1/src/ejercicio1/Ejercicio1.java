/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author user
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Titular t = new Titular("Nicolas Demiryi", "39717139");
        Pasaporte p = new Pasaporte("P1234567", "2025-01-01", "imagenA", "jpg", t);
        System.out.println(p);
        System.out.println(t);
    }
    
}
