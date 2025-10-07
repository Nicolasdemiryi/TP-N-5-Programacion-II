/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio6;

/**
 *
 * @author user
 */
public class Ejercicio6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ClienteReserva c = new ClienteReserva("Nicolas", "3434690830");
        Mesa m = new Mesa(5, 4);
        Reserva r = new Reserva("2025-10-10", "20:00", c, m);
        System.out.println(r);
    }
    
}
