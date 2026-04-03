package controlador;

import javax.swing.JOptionPane;

import modelo.CompraDTO;
import modelo.ProductoDTO;
import modelo.UsuarioDTO;
import servicio.CompraServise;
import servicio.ValidacionService;
import vista.TablasCompras;
import vista.VentanaDatos;
import vista.VentanaPrincipal;
import vista.VentanaResultado;

public class ControladorPrincipal {
	
	
	TablasCompras tabla = new TablasCompras();
	ValidacionService vs = new ValidacionService();
    VentanaPrincipal vista = new VentanaPrincipal();
    CompraServise cs = new CompraServise();

    public ControladorPrincipal() {
    	

        vista.botones.btnComprar.addActionListener(e -> comprar());
        vista.botones.btnDatos.addActionListener(e -> verDatos());
        vista.botones.btnLimpiar.addActionListener(e -> limpiar());
    }

    private double totalGeneral = 0;

    private void comprar() {

        int op = JOptionPane.showConfirmDialog(null, "¿Desea realizar la compra?");
        if (op != JOptionPane.YES_OPTION) return;

        
        if (!vs.esNumero(vista.form.txtPrecio.getText())) {
            JOptionPane.showMessageDialog(null, "Precio inválido");
            return;
        }

        
        if (!vs.esNumero(vista.form.txtCantidad.getText())) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida");
            return;
        }

        
        if (vista.form.txtNombre.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese nombre");
            return;
        }

        try {
            UsuarioDTO u = new UsuarioDTO(
                    vista.form.txtNombre.getText(),
                    "",
                    0,
                    "",
                    vista.form.cbTipo.getSelectedItem().toString()
            );

            ProductoDTO p = new ProductoDTO(
                    "Prod",
                    Double.parseDouble(vista.form.txtPrecio.getText())
            );

            CompraDTO c = new CompraDTO(
                    u,
                    p,
                    Integer.parseInt(vista.form.txtCantidad.getText())
            );

            double subtotal = cs.total(c);
            double total = cs.totalPagar(c);
            double descuento = subtotal - total;

            totalGeneral += total;

            tabla.modelo.addRow(new Object[]{
                    u.getNombre(),
                    p.getNombre(),
                    c.getCantidad(),
                    total
            });

            new VentanaResultado(
                    "Subtotal: $" + subtotal +
                    "\nDescuento: $" + descuento +
                    "\nTotal: $" + total +
                    "\nTotal general: $" + totalGeneral
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
    private void verDatos() {
        new VentanaDatos("Nombre: " + vista.form.txtNombre.getText());
    }
    
    private void limpiar() {
        vista.form.txtNombre.setText("");
        vista.form.txtPrecio.setText("");
        vista.form.txtCantidad.setText("");
        vista.form.cbTipo.setSelectedIndex(0);
    }
}