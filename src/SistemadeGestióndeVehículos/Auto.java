/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemadeGestióndeVehículos;

/**
 *
 * @author USUARIO
 */
public class Auto extends Vehiculo{
    
    private String tipoCombustible;

    public Auto() {
        super();
        this.tipoCombustible = "porAsignar";
    }

    public Auto(String marca, String color, String tipoCombustible) {
        super(marca, color);
        this.tipoCombustible = tipoCombustible;
    }
    
    @Override
    public String mostrarInfo(){
        String info = "Informacion del AUTO: \n Marca: " 
        + super.getMarca() + "\n Color: " + super.getColor() + " \n Tipo Combustible: " + this.tipoCombustible ;
        return info;
    }
    
}
