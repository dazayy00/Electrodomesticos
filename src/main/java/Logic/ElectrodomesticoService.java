/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.*;

/**
 *
 * @author johan
 */
public class ElectrodomesticoService {
    public static String obtenerTotalesComoTexto(Electrodomestico[] lista) {
        double totalElectrodomesticos = 0;
        double totalLavadoras = 0;
        double totalTelevisiones = 0;

        StringBuilder sb = new StringBuilder("📊 RESULTADOS:\n\n");

        for (Electrodomestico e : lista) {
            double precio = e.precioFinal();
            totalElectrodomesticos += precio;

            String tipo = e.getClass().getSimpleName();
            sb.append(String.format("%-12s → Precio Final: %.2f €%n", tipo, precio));

            if (e instanceof Lavadora) totalLavadoras += precio;
            else if (e instanceof Television) totalTelevisiones += precio;
        }

        sb.append("\n-------------------------------\n");
        sb.append(String.format("Total Electrodomésticos: %.2f €%n", totalElectrodomesticos));
        sb.append(String.format("Total Lavadoras: %.2f €%n", totalLavadoras));
        sb.append(String.format("Total Televisiones: %.2f €%n", totalTelevisiones));

        return sb.toString();
    }
}
