package modelo;

public class CompraDTO {
    private UsuarioDTO usuario;
    private ProductoDTO producto;
    private int cantidad;

    public CompraDTO(UsuarioDTO usuario, ProductoDTO producto, int cantidad) {
        this.usuario = usuario;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public UsuarioDTO getUsuario() { return usuario; }
    public ProductoDTO getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
}