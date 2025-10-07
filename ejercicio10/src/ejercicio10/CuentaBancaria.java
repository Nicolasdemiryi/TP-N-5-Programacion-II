/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

/**
 *
 * @author user
 */
public class CuentaBancaria {
    private String cbu; 
    private double saldo; 
    private ClaveSeguridad clave; // composición 
    private TitularCuenta titular; // asociación bidireccional 
    public CuentaBancaria(String cbu, double saldo, String codigoClave, String fechaModificacion, TitularCuenta titular) { 
        this.cbu = cbu;
        this.saldo = saldo; 
        this.clave = new ClaveSeguridad(codigoClave, fechaModificacion); // creada internamente 
        this.titular = titular; 
        if (titular != null) titular.setCuenta(this); 
    } 
    public String toString() { 
        return "Cuenta[" + cbu + ", saldo=" + saldo + ", " + clave + "]"; 
    }
}
