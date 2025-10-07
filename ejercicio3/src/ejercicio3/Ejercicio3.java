/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author user
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Autor a = new Autor("J. R. R. Tolkien", "Sudafrica");
        Editorial e = new Editorial("Minotauro", "Corrientes 239");
        Libro l = new Libro("El señor de los anillos: La comunidad del Anillo", "978-3-16-148410-0", a, e);
        System.out.println(l);
    }
    
}
