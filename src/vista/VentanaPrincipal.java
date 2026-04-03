package vista;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    public PanelFormularios form = new PanelFormularios();
    public PanelBotones botones = new PanelBotones();

    public VentanaPrincipal() {
        setTitle("ELECTRICOS ALEJO V1.0");
        setSize(400,300);
        setLayout(new java.awt.BorderLayout());

        form.setBackground(new java.awt.Color(240, 248, 255));
        botones.setBackground(new java.awt.Color(200, 220, 255));

        add(form, java.awt.BorderLayout.CENTER);
        add(botones, java.awt.BorderLayout.SOUTH);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}