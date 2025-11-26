package ejercicio.mcd;

public class CalcularMCD {

    // Constructor privado para evitar instanciación
    private CalcularMCD() {
        throw new UnsupportedOperationException("Clase de utilidad, no debe instanciarse");
    }

    public static int calcularMCD(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }
}


