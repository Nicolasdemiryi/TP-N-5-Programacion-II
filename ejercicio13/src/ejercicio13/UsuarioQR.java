/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio13;

/**
 *
 * @author user
 */
public class UsuarioQR {
    private String nombre; 
    private String email; 
    public UsuarioQR(String nombre, String email) { 
        this.nombre = nombre; 
        this.email = email; 
    } 
    public String toString() { 
        return "Usuario[" + nombre + ", " + email + "]"; 
    }
}
