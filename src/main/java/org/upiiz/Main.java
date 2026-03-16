package org.upiiz;

import org.upiiz.controlador.Controlador;
import org.upiiz.vista.VentanaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Establecer look and feel del sistema
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Crear la vista
            VentanaPrincipal vista = new VentanaPrincipal();

            // Crear el controlador
            Controlador controlador = new Controlador(vista);

            // Asignar el controlador a la vista
            vista.setControlador(controlador);

            // Mostrar la ventana
            vista.setVisible(true);
        });
    }
}