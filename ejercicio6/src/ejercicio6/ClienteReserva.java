/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6;

/**
 *
 * @author user
 */
public class ClienteReserva {
    private String nombre;
    private String telefono;
    public ClienteReserva(String nombre, String telefono) {
        this.nombre = nombre; this.telefono = telefono; 
    } 
    public String toString() {
        return "Cliente[" + nombre + ", tel=" + telefono + "]"; 
    }
}
