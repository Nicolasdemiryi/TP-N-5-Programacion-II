/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio12;

/**
 *
 * @author user
 */
public class Ejercicio12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Contribuyente c = new Contribuyente("Empresa S.A.", "30-99999999-8"); 
        Impuesto i = new Impuesto(10000); 
        Calculadora calc = new Calculadora(); 
        calc.calcular(i);
    }
    
}
