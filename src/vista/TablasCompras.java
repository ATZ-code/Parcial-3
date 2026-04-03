package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TablasCompras extends JFrame {

    public DefaultTableModel modelo;

    public TablasCompras() {
        setTitle("Historial de Compras");
        setSize(400,300);

        String[] columnas = {"Nombre", "Producto", "Cantidad", "Total"};
        modelo = new DefaultTableModel(columnas, 0);

        JTable tabla = new JTable(modelo);
        add(new JScrollPane(tabla));

        setVisible(true);
    }
}