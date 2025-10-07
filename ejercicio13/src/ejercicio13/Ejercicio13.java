/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio13;

/**
 *
 * @author user
 */
public class Ejercicio13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        UsuarioQR u = new UsuarioQR("Martin", "martin@mail.com"); 
        GeneradorQR gen = new GeneradorQR(); 
        CodigoQR qr = gen.generar("www.example.com", u); 
        System.out.println(qr);
    }
    
}
