package Actividad4_POO;

import java.util.HashMap;
import java.util.Map;

// Excepción cuando el parámetro símbolo es nulo
class SimboloNuloException extends Exception {
    public SimboloNuloException(String mensaje) {
        super(mensaje);
    }
}

// Excepción cuando se consulta o manipula un símbolo inexistente
class SimboloNoEncontradoException extends Exception {
    public SimboloNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

// Excepción cuando el código numérico está fuera del rango ASCII estándar (0 - 127)
class CodigoAsciiInvalidoException extends Exception {
    public CodigoAsciiInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class TablaASCII {
    private final Map<String, Integer> tabla;

    public TablaASCII() {
        this.tabla = new HashMap<>();
    }

    public int get(String simbolo) throws SimboloNuloException, SimboloNoEncontradoException {
        if (simbolo == null) {
            throw new SimboloNuloException("No se puede buscar un símbolo nulo.");
        }
        if (!tabla.containsKey(simbolo)) {
            throw new SimboloNoEncontradoException("El símbolo '" + simbolo + "' no existe en la tabla ASCII.");
        }
        return tabla.get(simbolo);
    }

    public void set(String simbolo, int numero) throws SimboloNuloException, CodigoAsciiInvalidoException {
        if (simbolo == null) {
            throw new SimboloNuloException("No se puede registrar un símbolo nulo.");
        }
        if (numero < 0 || numero > 127) {
            throw new CodigoAsciiInvalidoException("El valor ASCII debe estar entre 0 y 127. Recibido: " + numero);
        }
        tabla.put(simbolo, numero);
    }
}

public class PruebaTablaASCII {
    public static void main(String[] args) {
        TablaASCII ascii = new TablaASCII();

        try {
            ascii.set("A", 65);
            ascii.set("0", 48);
            ascii.set("@", 64);

            System.out.println("Valor de 'A': " + ascii.get("A"));
            System.out.println("Valor de '@': " + ascii.get("@"));

            // Provocando excepción por símbolo inexistente
            System.out.println("Valor de 'Z': " + ascii.get("Z"));
        } catch (SimboloNuloException | SimboloNoEncontradoException | CodigoAsciiInvalidoException e) {
            System.out.println("Error en tabla ASCII: " + e.getMessage());
        }

        try {
            // Provocando excepción por valor nulo
            ascii.set(null, 66);
        } catch (SimboloNuloException | CodigoAsciiInvalidoException e) {
            System.out.println("Error al asignar símbolo nulo: " + e.getMessage());
        }
    }
}
