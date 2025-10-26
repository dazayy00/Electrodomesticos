/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public class Lavadora extends Electrodomestico{
    private static final double CARGA_DEF = 5;
    private double carga;
    
    public Lavadora(){
        this(PRECIO_BASE_DEF, COLOR_DEF, CONSUMO_DEF, PESO_DEF, CARGA_DEF);
    }
    
    public Lavadora(double precio, double peso){
        this(precio, COLOR_DEF, CONSUMO_DEF, peso, CARGA_DEF);
    }

    public Lavadora(double precioBase, String color, char consumoEnergetico, double peso, double carga) {
        super(precioBase, color, consumoEnergetico, peso);
        this.carga = carga;
    }

    public double getCarga() {
        return carga;
    }
    
    @Override
    public double precioFinal(){
        double precio = super.calcularPrecioBase();
        if(carga > 30) precio += 50;
        return precio;
    }
}
