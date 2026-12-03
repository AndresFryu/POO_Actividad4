package Actividad4_POO;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

class OperacionesMatematicas {

    private static final double EPSILON = 1e-9;
    private static final String DIGITOS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // 1. Calcular la pendiente de una recta entre (x1, y1) y (x2, y2)
    public double calcularPendiente(double x1, double y1, double x2, double y2) {
        double deltaX = x2 - x1;
        if (Math.abs(deltaX) < EPSILON) {
            throw new ArithmeticException("La recta es vertical (x1 ≈ x2); la pendiente no está definida.");
        }
        return (y2 - y1) / deltaX;
    }

    // 2. Calcular el punto medio de un segmento entre (x1, y1) y (x2, y2)
    public double[] calcularPuntoMedio(double x1, double y1, double x2, double y2) {
        return new double[] { (x1 + x2) / 2.0, (y1 + y2) / 2.0 };
    }

    // 3. Calcular las raíces reales de ax^2 + bx + c = 0
    public double[] calcularRaicesCuadraticas(double a, double b, double c) {
        if (Math.abs(a) < EPSILON) {
            throw new ArithmeticException("El coeficiente 'a' no puede ser cero en una ecuación cuadrática.");
        }
        double discriminante = (b * b) - (4.0 * a * c);
        if (Math.abs(discriminante) < EPSILON) {
            discriminante = 0.0;
        }
        if (discriminante < 0.0) {
            throw new ArithmeticException("No existen raíces reales (discriminante negativo: " + discriminante + ").");
        }
        if (discriminante == 0.0) {
            double raizUnica = -b / (2.0 * a);
            return new double[] { raizUnica };
        }
        double raizDisc = Math.sqrt(discriminante);
        double r1 = (-b - raizDisc) / (2.0 * a);
        double r2 = (-b + raizDisc) / (2.0 * a);
        return new double[] { r1, r2 };
    }

    // 4. Convertir un número entero en base 10 a base b (2 <= b <= 36)
    public String convertirBase10ABase(int numero, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("La base debe estar entre 2 y 36. Recibida: " + base);
        }
        if (numero == 0) {
            return "0";
        }

        boolean esNegativo = numero < 0;
        long valor = Math.abs((long) numero);
        StringBuilder sb = new StringBuilder();

        while (valor > 0) {
            int residuo = (int) (valor % base);
            sb.append(DIGITOS.charAt(residuo));
            valor /= base;
        }
        if (esNegativo) {
            sb.append('-');
        }
        return sb.reverse().toString();
    }
}

public class Main {
    public static void main(String[] args) {
        OperacionesMatematicas ops = new OperacionesMatematicas();
        Scanner sc = new Scanner(System.in);

        // 1. Pendiente y punto medio
        try {
            double m = ops.calcularPendiente(1, 2, 3, 6);
            double[] pm = ops.calcularPuntoMedio(1, 2, 3, 6);
            System.out.println("Pendiente: " + m);
            System.out.println("Punto medio: " + Arrays.toString(pm));
        } catch (ArithmeticException e) {
            System.out.println("Error al calcular pendiente: " + e.getMessage());
        }

        // 2. Ecuación cuadrática
        try {
            double[] raices = ops.calcularRaicesCuadraticas(1, -5, 6);
            System.out.println("Raíces cuadráticas: " + Arrays.toString(raices));
        } catch (ArithmeticException e) {
            System.out.println("Error en ecuación cuadrática: " + e.getMessage());
        }

        // 3. Conversión de base 10 a base b con lectura por teclado
        try {
            System.out.print("Ingrese un número entero en base 10: ");
            int numero = sc.nextInt();
            System.out.print("Ingrese la base destino (entre 2 y 36): ");
            int base = sc.nextInt();

            String convertido = ops.convertirBase10ABase(numero, base);
            System.out.println("Número en base " + base + ": " + convertido);
        } catch (InputMismatchException e) {
            System.out.println("Error de entrada: debe ingresar valores enteros válidos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error de base: " + e.getMessage());
        }

        // 4. Ejemplo de captura de ArithmeticException en recta vertical
        try {
            System.out.println("Probando recta vertical (x1 = 2, x2 = 2)...");
            double mVertical = ops.calcularPendiente(2, 1, 2, 7);
            System.out.println("Pendiente: " + mVertical);
        } catch (ArithmeticException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        sc.close();
    }
}