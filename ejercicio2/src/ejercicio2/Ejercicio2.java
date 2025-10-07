/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author user
 */
public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Bateria b = new Bateria("BT-1000", 4000);
       Usuario u = new Usuario("Nicolas", "39717139");
       Celular c = new Celular("359876543210123", "Celular", "X1", b, u);
       System.out.println(c);
       System.out.println(u);
    }
    
}
