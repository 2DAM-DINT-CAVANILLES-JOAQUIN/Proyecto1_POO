/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeVehículos;

/**
 *
 * @author USUARIO
 */
public class Vehiculo {

    private String marca;
    private String color;
    
    //constructor por default
    public Vehiculo(){
        this.marca = "porDefinir";
        this.color = "porDefinir";
    }

    //constructor por parametros
    public Vehiculo(String marca, String color) {
        this.marca = marca;
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    public String mostrarInfo(){
        String info = "Vehiculo -> " + "Marca " + this.marca + "color: " + this.color;
        //System.out.println("Vehiculo{" + "marca=" + this.marca + ", color=" + this.color + '}');
        
        return info;
    }
    
}
