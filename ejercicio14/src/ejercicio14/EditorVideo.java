/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio14;

/**
 *
 * @author user
 */
public class EditorVideo {
    // dependencia de creación: exportar crea un Render localmente
    public Render exportar(String formato, Proyecto proyecto) {
        System.out.println("Exportando proyecto " + proyecto + " al formato " + formato);
        Render r = new Render(formato);
        // proceso simulado...
        return r;
    }
}
