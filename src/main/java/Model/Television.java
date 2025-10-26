/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public class Television extends Electrodomestico{
    private static final int RESOLUCION_DEF = 20;
    private static final boolean SINTONIZADOR_DEF = false;
    
    private int resolucion;
    private boolean sintonizadorTDT;
    
    public Television() {
        this(PRECIO_BASE_DEF, COLOR_DEF, CONSUMO_DEF, PESO_DEF, RESOLUCION_DEF, SINTONIZADOR_DEF);
    }

    public Television(double precio, double peso) {
        this(precio, COLOR_DEF, CONSUMO_DEF, peso, RESOLUCION_DEF, SINTONIZADOR_DEF);
    }

    public Television(double precioBase, String color, char consumoEnergetico, double peso, int resolucion, boolean sintonizadorTDT) {
        super(precioBase, color, consumoEnergetico, peso);
        this.resolucion = resolucion;
        this.sintonizadorTDT = sintonizadorTDT;
    }
    
    /*
    public Television(int resolucion, boolean sintonizadorTDT, double precioBase, String color, char consumoEnergetico, double peso) {
        super(precioBase, color, consumoEnergetico, peso);
        this.resolucion = resolucion;
        this.sintonizadorTDT = sintonizadorTDT;
    } */

    public int getResolucion() {
        return resolucion;
    }

    public boolean isSintonizadorTDT() {
        return sintonizadorTDT;
    }
    
    @Override
    public double precioFinal(){
        double precio = super.calcularPrecioBase();
        if (resolucion > 40) precio += precio * 0.3;
        if (sintonizadorTDT) precio += 50;
        return precio;
    }
}
