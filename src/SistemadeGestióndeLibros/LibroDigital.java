/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeLibros;

/**
 *
 * @author USUARIO
 */
public class LibroDigital extends Libro{
    
    double tamañoArchivo;

    public LibroDigital() {
        super();
        this.tamañoArchivo = 0.00;
    }
    
    public LibroDigital(String titulo, String autor, double tamañoArchivo){
        super(titulo, autor);
        this.tamañoArchivo = tamañoArchivo;
    }

    public double getTamañoArchivo() {
        return tamañoArchivo;
    }

    public void setTamañoArchivo(double tamañoArchivo) {
        this.tamañoArchivo = tamañoArchivo;
    }

        
    @Override
    public String mostrarInfo(){
        String informacionLibro = "Titulo: " + super.getTitulo() + "\nAutor: " + super.getAutor() 
                + "\nTamaño de archivo: " + this.tamañoArchivo + "MB";
        return informacionLibro;
    }
    
}
