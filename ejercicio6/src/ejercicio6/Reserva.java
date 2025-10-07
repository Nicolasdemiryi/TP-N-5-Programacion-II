/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6;

/**
 *
 * @author user
 */
public class Reserva {
    private String fecha;
    private String hora;
    private ClienteReserva cliente; // asociación unidireccional: Reserva -> Cliente 
    private Mesa mesa; // agregación: mesa provista desde afuera 
    public Reserva(String fecha, String hora, ClienteReserva cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }
   
    public String toString() { return "Reserva[" + fecha + " " + hora + ", cliente=" + cliente + ", mesa=" + mesa + "]";
    }
    
}
