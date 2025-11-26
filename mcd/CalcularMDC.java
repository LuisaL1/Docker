package ejercicio.mcd;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

import static ejercicio.mcd.CalcularMCD.calcularMCD;

public class CalcularMDC {

    private static final Logger logger = Logger.getLogger(CalcularMDC.class.getName());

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
}

    // Método lógico separado: algoritmo de Euclides
