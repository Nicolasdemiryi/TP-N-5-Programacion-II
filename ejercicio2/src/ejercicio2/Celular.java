/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author user
 */
public class Celular {
    private String imei;
    private String marca;
    private String modelo;
    private Bateria bateria; // agregación (se pasa desde afuera)
    private Usuario usuario; // asociación bidireccional
    
    public Celular(String imei, String marca, String modelo, Bateria bateria, Usuario usuario) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria; // no la creamos; se agrega
        this.usuario = usuario;
        if (usuario != null) usuario.setCelular(this);
        
    }
    
    public String toString(){
        return "Celular[" + marca + " " + modelo + ", IMEI=" + imei + ", bateria=" + bateria + "]";
        
    }
}
