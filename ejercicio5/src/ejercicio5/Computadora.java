/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author user
 */
public class Computadora {
    private String marca;
    private String numeroSerie;
    private PlacaMadre placaMadre; // composición
    private Propietario propietario; // asociación bidireccional
    

    public Computadora(String marca, String numeroSerie, String placaModelo, String placaChipset, Propietario propietario){
       this.marca = marca;
       this.numeroSerie = numeroSerie;
       this.placaMadre = new PlacaMadre(placaModelo, placaChipset); // creada aquí -> composición
       this.propietario = propietario;
       if (propietario != null) propietario.setComputadora(this); 
    }
    public String toString() { 
        return "Computadora[" + marca + " SN:" + numeroSerie + ", placa=" + placaMadre + "]";
    }
} 



        
    
    
}
