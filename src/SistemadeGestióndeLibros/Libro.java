/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeLibros;

/**
 *
 * @author USUARIO
 */
public class Libro {
    
    private String titulo;
    private String autor;
    
    public Libro(){
        this.titulo = "por asignar";
        this.autor = "por asignar";
    }

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    
  
    public String mostrarInfo(){
        String informacionLibro = "Titulo: " + this.titulo + "Autor: " + this.autor;
        return informacionLibro;
    }
    
}
