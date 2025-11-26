package docker;

public class CalcularMCDLuisa {

    // Constructor privado para evitar instanciación
    private CalcularMCDLuisa() {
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