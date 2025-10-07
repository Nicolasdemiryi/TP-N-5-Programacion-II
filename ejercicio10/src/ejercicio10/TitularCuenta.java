/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

/**
 *
 * @author user
 */
public class TitularCuenta {
    private String nombre; 
    private String dni; 
    private CuentaBancaria cuenta; // asociación bidireccional 
    public TitularCuenta(String nombre, String dni) { 
        this.nombre = nombre; 
        this.dni = dni; 
    } 
    public void setCuenta(CuentaBancaria c) {
        this.cuenta = c; 
    } 
    public String toString() { 
        return "Titular[" + nombre + ", " + dni + "]"; 
    }
}
