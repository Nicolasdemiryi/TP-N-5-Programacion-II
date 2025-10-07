/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6;

/**
 *
 * @author user
 */
public class Mesa {
    private int numero;
    private int capacidad;
    public Mesa(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    } 
    public String toString() {
        return "Mesa[" + numero + ", cap=" + capacidad + "]";
    }
    
}
