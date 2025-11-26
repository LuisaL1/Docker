package docker;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CalcularMDCLuisa {

    private static final Logger logger = Logger.getLogger(CalcularMDCLuisa.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        logger.log(Level.INFO, "Ingrese el primer número:");
        int a = scanner.nextInt();

        logger.log(Level.INFO, "Ingrese el segundo número:");
        int b = scanner.nextInt();

        int mcd = calcularMCD(a, b);

        logger.log(Level.INFO, "El MCD es: {0}", mcd);

        scanner.close();
    }

    // Método lógico separado: algoritmo de Euclides
    public static int calcularMCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}