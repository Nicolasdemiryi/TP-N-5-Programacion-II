/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author user
 */
public class TarjetaDeCredito {
    private String numero;
    private String fechaVencimiento;
    private Cliente cliente; // asociación bidireccional
    private Banco banco; // agregación
    
    
    public TarjetaDeCredito(String numero, String fechaVencimiento, Cliente cliente, Banco banco) {
       this.numero = numero;
       this.fechaVencimiento = fechaVencimiento;
       this.cliente = cliente;
       this.banco = banco; // provisto desde afuera
       if (cliente != null) cliente.setTarjeta(this);
       
    }
    
    public String toString() { return "Tarjeta[" + numero + ", venc=" + fechaVencimiento + ", banco=" + banco + "]"; }
}
