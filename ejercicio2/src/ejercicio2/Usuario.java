/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author user
 */
public class Usuario {
    private String nombre;
    private String dni;
    private Celular celular; // asociación bidireccional
    
    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }
    
    public void setCelular(Celular celular) {
        this.celular = celular;
    }
    
    public String toString() { return "Usuario[" + nombre + ", " + dni + "]"; }
    
    
}
