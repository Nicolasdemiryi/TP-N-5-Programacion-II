/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author user
 */
public class Ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Banco b = new Banco("Banco X", "30-12345678-9"); Cliente c = new Cliente("Nico", "39717139");
        TarjetaDeCredito t = new TarjetaDeCredito("4111222233334444", "12/27", c, b);
        System.out.println(t);
        System.out.println(c);
    }
    
}
