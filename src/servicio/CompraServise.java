package servicio;

import modelo.CompraDTO;

public class CompraServise {

    DescuentoServise ds = new DescuentoServise();

    public double total(CompraDTO c) {
        return c.getProducto().getPrecio() * c.getCantidad();
    }

    public double totalPagar(CompraDTO c) {
        double total = total(c);
        double desc = ds.calcular(c.getUsuario().getTipo(), total);
        return total - desc;
    }
}