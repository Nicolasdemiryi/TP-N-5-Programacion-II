/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author user
 */
public class Propietario {
    private String nombre;
    private String dni;
    private Computadora computadora; // asociación bidireccional
    public Propietario(String nombre, String dni) { 
        this.nombre = nombre;
        this.dni = dni;
    }
    public String toString() { 
        return "Propietario[" + nombre + ", " + dni + "]";
    }
}
