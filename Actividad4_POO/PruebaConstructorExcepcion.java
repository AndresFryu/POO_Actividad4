package Actividad4_POO;

// Excepción personalizada para datos inválidos en el constructor
class PrecioInvalidoException extends Exception {
    public PrecioInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) throws PrecioInvalidoException {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacío.");
        }
        if (precio <= 0) {
            throw new PrecioInvalidoException("El precio debe ser mayor que cero. Recibido: " + precio);
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}

public class PruebaConstructorExcepcion {
    public static void main(String[] args) {
        try {
            System.out.println("Intentando crear producto válido...");
            Producto p1 = new Producto("Multímetro", 85000);
            System.out.println("Creado: " + p1.getNombre() + " ($" + p1.getPrecio() + ")");

            System.out.println("\nIntentando crear producto con precio inválido...");
            Producto p2 = new Producto("Osciloscopio", -150);
            System.out.println("Esta línea no se ejecutará si se lanza la excepción.");
        } catch (PrecioInvalidoException | IllegalArgumentException e) {
            System.out.println("Excepción capturada desde el constructor: " + e.getMessage());
        } finally {
            System.out.println("\nBloque finally ejecutado: fin del intento de creación.");
        }
    }
}