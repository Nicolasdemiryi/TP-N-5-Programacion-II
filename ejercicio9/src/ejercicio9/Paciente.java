/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9;

/**
 *
 * @author user
 */
public class Paciente {
    private String nombre; 
    private String obraSocial; 
    public Paciente(String nombre, String obraSocial) { 
        this.nombre = nombre; 
        this.obraSocial = obraSocial; } 
    public String toString() { 
        return "Paciente[" + nombre + ", OS=" + obraSocial + "]"; 
    }
}
