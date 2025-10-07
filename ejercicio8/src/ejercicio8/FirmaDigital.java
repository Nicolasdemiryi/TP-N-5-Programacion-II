/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8;

/**
 *
 * @author user
 */
public class FirmaDigital {
    private String codigoHash; 
    private String fecha; 
    private UsuarioFirma usuario; // agregación (usuario provisto) 
    public FirmaDigital(String codigoHash, String fecha, UsuarioFirma usuario) { 
        this.codigoHash = codigoHash; 
        this.fecha = fecha; 
        this.usuario = usuario; 
    } 
    public String toString() { 
        return "Firma[" + codigoHash + ", " + fecha + ", por=" + (usuario!=null? usuario.toString() : "null") + "]"; 
    }
}
