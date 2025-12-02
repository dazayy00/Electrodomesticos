/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GUI;

import Logic.ElectrodomesticoService;
import Model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private JTextArea textArea;
    private JButton btnMostrar;
    private JButton btnSalir;
    private JButton btnAgregarLavadora;
    private JButton btnAgregarTelevision;

    private ArrayList<Electrodomestico> lista = new ArrayList<>();

    public MainFrame() {
        setTitle("Sistema de Electrodomésticos");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(textArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        btnAgregarLavadora = new JButton("Agregar Lavadora");
        btnAgregarTelevision = new JButton("Agregar Televisión");
        btnMostrar = new JButton("Mostrar Totales");
        btnSalir = new JButton("Salir");

        buttonPanel.add(btnAgregarLavadora);
        buttonPanel.add(btnAgregarTelevision);
        buttonPanel.add(btnMostrar);
        buttonPanel.add(btnSalir);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        btnAgregarLavadora.addActionListener(this::agregarLavadora);
        btnAgregarTelevision.addActionListener(this::agregarTelevision);

        btnMostrar.addActionListener(e -> mostrarResultados());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void agregarLavadora(ActionEvent e) {
        try {
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio base:"));
            double peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese peso:"));
            double carga = Double.parseDouble(JOptionPane.showInputDialog("Ingrese carga (kg):"));
            String color = JOptionPane.showInputDialog("Ingrese color:");
            char consumo = JOptionPane.showInputDialog("Consumo energético (A-F):").toUpperCase().charAt(0);

            Lavadora lav = new Lavadora(precio, color, consumo, peso, carga);
            lista.add(lav);

            JOptionPane.showMessageDialog(this, "Lavadora agregada correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos ingresados.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarTelevision(ActionEvent e) {
        try {
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio base:"));
            double peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese peso:"));
            int resolucion = Integer.parseInt(JOptionPane.showInputDialog("Resolución en pulgadas:"));

            int opcion = JOptionPane.showConfirmDialog(this, "¿Tiene sintonizador TDT?",
                    "Sintonizador", JOptionPane.YES_NO_OPTION);

            boolean tdt = opcion == JOptionPane.YES_OPTION;

            String color = JOptionPane.showInputDialog("Ingrese color:");
            char consumo = JOptionPane.showInputDialog("Consumo energético (A-F):").toUpperCase().charAt(0);

            Television tv = new Television(precio, color, consumo, peso, resolucion, tdt);
            lista.add(tv);

            JOptionPane.showMessageDialog(this, "Televisión agregada correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos ingresados.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarResultados() {
        if (lista.isEmpty()) {
            textArea.setText("No hay electrodomésticos agregados.");
            return;
        }

        Electrodomestico[] array = lista.toArray(new Electrodomestico[0]);
        String resultado = ElectrodomesticoService.obtenerTotalesComoTexto(array);

        textArea.setText(resultado);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame ventana = new MainFrame();
            ventana.setVisible(true);
        });
    }
}