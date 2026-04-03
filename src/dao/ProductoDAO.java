package dao;

import modelo.ProductoDTO;

public class ProductoDAO {
    public void guardar(ProductoDTO p) {
        System.out.println("Producto guardado: " + p.getNombre());
    }
}