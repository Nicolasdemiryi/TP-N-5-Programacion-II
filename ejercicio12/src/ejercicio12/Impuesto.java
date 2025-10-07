/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio12;

/**
 *
 * @author user
 */
public class Impuesto {
    private double monto; 
    public Impuesto(double monto) { 
        this.monto = monto; 
    } 
    public double getMonto() { 
        return monto; 
    } 
    public String toString() { 
        return "Impuesto[monto=" + monto + "]"; 
    }
}
