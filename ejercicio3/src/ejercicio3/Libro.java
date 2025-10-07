/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author user
 */
public class Libro {
    private String titulo;
    private String isbn;
    private Autor autor; // asociación unidireccional: Libro -> Autor
    private Editorial editorial; // agregación: editorial provista desde afuera
    
    public Libro(String titulo, String isbn, Autor autor, Editorial editorial) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.editorial = editorial;
    }
    public String toString() { return "Libro[" + titulo + ", ISBN=" + isbn + ", autor=" + autor + ", editorial=" + editorial + "]"; }
}


