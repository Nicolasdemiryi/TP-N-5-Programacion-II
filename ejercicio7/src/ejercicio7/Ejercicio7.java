/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio7;

/**
 *
 * @author user
 */
public class Ejercicio7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Motor m = new Motor("Diesel", "MTR-1000"); 
        Conductor c = new Conductor("Esteban", "B1234567");
        Vehiculo v = new Vehiculo("ABC123", "Camion", m, c);
        System.out.println(v);
        System.out.println(c);
    }
    
}
