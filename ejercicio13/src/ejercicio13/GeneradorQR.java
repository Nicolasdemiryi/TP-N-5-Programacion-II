/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio13;

/**
 *
 * @author user
 */
public class GeneradorQR {
    // dependencia de creación: crea CodigoQR dentro del metodo 
    public CodigoQR generar(String valor, UsuarioQR usuario) { // aquí se crea el CodigoQR (no se guarda como atributo) 
        CodigoQR codigo = new CodigoQR(valor + "-" + usuario.toString()); 
        System.out.println("Generado QR para " + usuario); 
        return codigo;
    }
}
