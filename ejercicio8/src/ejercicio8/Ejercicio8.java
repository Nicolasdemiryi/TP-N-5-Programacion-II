/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8;

/**
 *
 * @author user
 */
public class Ejercicio8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        UsuarioFirma u = new UsuarioFirma("Carla", "carla@mail.com"); 
        Documento doc = new Documento("Contrato", "Contenido...", "HASH123", "2025-09-01", u); 
        System.out.println(doc);
    }
    
}
