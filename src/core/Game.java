package core;

import UI.MainPanel;

import javax.swing.*;
import java.io.IOException;

public class Game extends JFrame {

    public Game() {
        // Configuración básica del JFrame
        setTitle("Cookie Clicker Aleko");
        setSize(800, 600); // tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centrar la ventana

        // Crear y añadir el MainPanel
        try {
            MainPanel mainPanel = new MainPanel();
            add(mainPanel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo cargar el juego", "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        setVisible(true);
    }

}
