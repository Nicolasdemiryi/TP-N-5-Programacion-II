/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio9;

/**
 *
 * @author user
 */
public class Ejercicio9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Paciente p = new Paciente("Mariana", "OSDE"); 
        Profesional prof = new Profesional("Dr. Ruiz", "Cardiología"); 
        CitaMedica c = new CitaMedica("2025-10-15", "09:30", p, prof); 
        System.out.println(c);
    }
    
}
