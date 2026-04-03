package vista;

import javax.swing.*;

public class VentanaDatos extends JFrame {
    public VentanaDatos(String datos) {
        setTitle("Datos");
        setSize(300,200);

        JTextArea area = new JTextArea(datos);
        add(area);

        setVisible(true);
    }
}