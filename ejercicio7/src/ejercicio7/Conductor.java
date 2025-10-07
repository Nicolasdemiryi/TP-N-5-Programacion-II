/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio7;

/**
 *
 * @author user
 */
public class Conductor {
    private String nombre;
    private String licencia;
    private Vehiculo vehiculo; // asociación bidireccional 
    public Conductor(String nombre, String licencia) { 
        this.nombre = nombre;
        this.licencia = licencia; 
    } 
    public void setVehiculo(Vehiculo v) { 
        this.vehiculo = v; 
    } 
    public String toString() {
        return "Conductor[" + nombre + ", lic=" + licencia + "]"; 
    }
}
