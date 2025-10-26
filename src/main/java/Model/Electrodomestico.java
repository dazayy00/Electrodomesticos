/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public abstract class Electrodomestico {
    protected static final double PRECIO_BASE_DEF = 100;
    protected static final String COLOR_DEF = "blanco";
    protected static final char CONSUMO_DEF = 'F';
    protected static final double PESO_DEF = 5;
    
    protected double precioBase;
    protected String color;
    protected char consumoEnergetico;
    protected double peso;

    public Electrodomestico() {
        this(PRECIO_BASE_DEF, COLOR_DEF, CONSUMO_DEF, PESO_DEF);
    }
    
    public Electrodomestico(double precioBase, double peso) {
        this(precioBase, COLOR_DEF, CONSUMO_DEF, peso);
    }

    public Electrodomestico(double precioBase, String color, char consumoEnergetico, double peso) {
        this.precioBase = precioBase;
        this.color = comprobarColor(color);
        this.consumoEnergetico = comprobarConsumoEnergetico(consumoEnergetico);
        this.peso = peso;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getColor() {
        return color;
    }

    public char getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public double getPeso() {
        return peso;
    }
    
    private char comprobarConsumoEnergetico(char letra){
        char mayus = Character.toUpperCase(letra);
        if(mayus >= 'A' && mayus <= 'F'){
            return mayus;
        }
        return CONSUMO_DEF;
    }
    
    private String comprobarColor(String color){
        String[] colores = {"blanco", "negro", "rojo", "azul", "gris"};
        for (String c : colores) {
            if(c.equalsIgnoreCase(color)) return c.toLowerCase();
        }
        return COLOR_DEF;
    }
    
    public double calcularPrecioBase(){
        double precioFinal = precioBase;
        
        switch (consumoEnergetico){
            case 'A' -> precioFinal += 100;
            case 'B' -> precioFinal += 80;
            case 'C' -> precioFinal += 60;
            case 'D' -> precioFinal += 50;
            case 'E' -> precioFinal += 30;
            case 'F' -> precioFinal += 10;
        }
        
        if(peso >= 0 && peso <= 20) precioFinal += 10;
        else if (peso < 50) precioFinal += 50;
        else if (peso < 80) precioFinal += 80;
        else precioFinal +=100;
        
        return precioFinal;
    }
    
    public abstract double precioFinal();
}
