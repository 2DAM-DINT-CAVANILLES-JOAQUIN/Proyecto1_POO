/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeVehículos;

/**
 *
 * @author USUARIO
 */
public class Moto extends Vehiculo{
    
    private int tipoCilindrada;

    public Moto(int tipoCilindrada) {
        super();
        this.tipoCilindrada = tipoCilindrada;
    }

    public Moto(String marca, String color,int tipoCilindrada) {
        super(marca, color);
        this.tipoCilindrada = tipoCilindrada;
    }
    
    @Override
    public String mostrarInfo(){
        String info = "Informacion de la moto: \n Marca: " 
        + super.getMarca() + "\n Color: " + super.getColor() + " \n Tipo Cilindrada: " + this.tipoCilindrada + "cc";
        
        return info;
    }
}
