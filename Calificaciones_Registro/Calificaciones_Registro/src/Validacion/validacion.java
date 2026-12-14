package Validacion;

public class validacion {

    // La nota debe estar entre 0 y 10
    public static boolean notaValida(double nota) {
        if (nota >= 0 && nota <= 10) {
            return true;
        } else {
            return false;
        }
    }
}
