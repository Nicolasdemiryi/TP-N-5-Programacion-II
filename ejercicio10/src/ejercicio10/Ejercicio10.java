/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio10;

/**
 *
 * @author user
 */
public class Ejercicio10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        TitularCuenta t = new TitularCuenta("Nicolas", "39717139"); 
        CuentaBancaria cb = new CuentaBancaria("0170099999999999999999", 12000.50, "ABC123", "2025-09-20", t);
        System.out.println(cb);
        System.out.println(t);
    }
    
}
