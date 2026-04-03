package servicio;

public class DescuentoServise {
    public double calcular(String tipo, double total) {
        switch (tipo) {
            case "A": return total * 0.40;
            case "B": return total * 0.20;
            case "C": return total * 0.10;
            default: return 0;
        }
    }
}