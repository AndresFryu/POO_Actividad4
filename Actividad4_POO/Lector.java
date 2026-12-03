package Actividad4_POO;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

class LectorArchivoTexto {

    // Punto 1: Lee el archivo y muestra su contenido tal cual en pantalla
    public void mostrarContenidoOriginal(String rutaArchivo) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }
    }

    // Punto 2: Lee el contenido del archivo y lo muestra todo en mayúsculas
    public void mostrarContenidoEnMayusculas(String rutaArchivo) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea.toUpperCase());
            }
        }
    }
}

public class Lector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LectorArchivoTexto lector = new LectorArchivoTexto();

        System.out.print("Ingrese el nombre o ruta del archivo de texto (ej. datos.txt): ");
        String nombreArchivo = sc.nextLine().trim();

        try {
            System.out.println("\n--- CONTENIDO ORIGINAL DEL ARCHIVO ---");
            lector.mostrarContenidoOriginal(nombreArchivo);

            System.out.println("\n--- CONTENIDO EN MAYÚSCULAS ---");
            lector.mostrarContenidoEnMayusculas(nombreArchivo);

        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo '" + nombreArchivo + "'. Verifica el nombre y la ubicación.");
        } catch (IOException e) {
            System.out.println("Error de entrada/salida al leer el archivo: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
