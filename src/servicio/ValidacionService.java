package servicio;

public class ValidacionService {

    public boolean esNumero(String valor) {
        try {
            Double.parseDouble(valor);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}