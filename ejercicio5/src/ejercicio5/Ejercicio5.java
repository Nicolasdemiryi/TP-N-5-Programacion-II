/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author user
 */
public class Ejercicio5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Propietario p = new Propietario("Nicolas", "39717139");
        Computadora pc = new Computadora("CompBrand", "SN-001", "MB-X1", "Z590", p);
        System.out.println(pc);
        System.out.println(p);
    }
    
}
