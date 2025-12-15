/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeLibros;

/**
 *
 * @author USUARIO
 */
public class LibroFisico extends Libro {

    private int numPaginas;

    public LibroFisico() {
        super();
        this.numPaginas = 0;
    }

    public LibroFisico(String titulo, String autor, int numPaginas) {
        super(titulo, autor);
        this.numPaginas = numPaginas;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }
    
    public String mostrarInfo(){
        String informacionLibro = "Titulo: " + super.getTitulo() + "\nAutor: " + super.getAutor() 
                + "\nnumero de paginas = " + this.numPaginas;
        return informacionLibro;
    }

}
