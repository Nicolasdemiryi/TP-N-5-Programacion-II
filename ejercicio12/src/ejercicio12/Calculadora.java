/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio12;

/**
 *
 * @author user
 */
public class Calculadora {
    // dependencia de uso: recibe Impuesto como parámetro 
    public void calcular(Impuesto impuesto) { 
        double monto = impuesto.getMonto();
     
    // ejemplo simple: mostrar el impuesto y calculo ficticio 
        System.out.println("Calculando impuesto: " + monto + " -> IVA simulado: " + (monto * 0.21));

    }
}
