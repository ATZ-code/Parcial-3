package vista;

import javax.swing.JTextArea;
import javax.swing.*;

public class VentanaResultado extends JFrame {
    public VentanaResultado(String resultado) {
        setTitle("Resultado");
        setSize(300,200);

        JTextArea area = new JTextArea(resultado);
        area.setEditable(false);
        add(area);
        

        setVisible(true);
    }
}