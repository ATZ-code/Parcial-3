package vista;

import javax.swing.*;

public class PanelFormularios extends JPanel {
    public JTextField txtNombre = new JTextField(10);
    public JTextField txtPrecio = new JTextField(10);
    public JTextField txtCantidad = new JTextField(10);
    public JComboBox<String> cbTipo = new JComboBox<>(new String[]{"", "A","B","C"});

    public PanelFormularios() {
        add(new JLabel("Nombre"));
        add(txtNombre);
        add(new JLabel("Precio"));
        add(txtPrecio);
        add(new JLabel("Cantidad"));
        add(txtCantidad);
        add(cbTipo);
    }
}