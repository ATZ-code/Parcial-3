package vista;

import javax.swing.*;

public class PanelBotones extends JPanel {
    public JButton btnComprar = new JButton("Comprar");
    public JButton btnDatos = new JButton("Datos");
    public JButton btnLimpiar = new JButton("Limpiar");

    public PanelBotones() {
        add(btnComprar);
        add(btnDatos);
        add(btnLimpiar);
        
        btnComprar.setBackground(java.awt.Color.GREEN);
        btnLimpiar.setBackground(java.awt.Color.RED);
        btnDatos.setBackground(java.awt.Color.CYAN);
    }
}