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
import java.awt.event.ActionListener;
/**
 *
 * @author johan
 */
public class MainFrame extends JFrame {
    private JTextArea textArea;
    private JButton btnMostrar;
    private JButton btnSalir;

    public MainFrame() {
        setTitle("Sistema de Electrodomésticos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Texto de resultados
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(textArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Botones
        JPanel buttonPanel = new JPanel();
        btnMostrar = new JButton("Mostrar Totales");
        btnSalir = new JButton("Salir");

        buttonPanel.add(btnMostrar);
        buttonPanel.add(btnSalir);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        // Eventos
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarResultados();
            }
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void mostrarResultados() {
        Electrodomestico[] lista = new Electrodomestico[6];

        lista[0] = new Lavadora(300, "blanco", 'B', 40, 35);
        lista[1] = new Television(400, "negro", 'C', 10, 50, true);
        lista[2] = new Lavadora(250, 60);
        lista[3] = new Television(500, 70);
        lista[4] = new Lavadora(450, "gris", 'D', 55, 28);
        lista[5] = new Television(350, "azul", 'E', 30, 42, false);

        String resultado = ElectrodomesticoService.obtenerTotalesComoTexto(lista);
        textArea.setText(resultado);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame ventana = new MainFrame();
            ventana.setVisible(true);
        });
    }
}
