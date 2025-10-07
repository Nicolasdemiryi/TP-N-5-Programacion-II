/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author user
 */
public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto; // composición
    private Titular titular; // asociación bidireccional
    
    public Pasaporte(String numero, String fechaEmision, String imagenFoto, String formatoFoto, Titular titular) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto(imagenFoto, formatoFoto); // creado internamente -> composición
        this.titular = titular;
        if (titular != null) {
            titular.setPasaporte(this);
        }
        
    }
    
    public String toString() {
        return "Pasaporte[" + numero + ", " + fechaEmision + ", " + foto + ", titular=" + (titular!=null? titular.getNombre() : "null") + "]";
    }
}
