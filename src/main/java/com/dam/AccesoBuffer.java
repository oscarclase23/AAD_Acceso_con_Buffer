package com.dam;

import java.io.*;

/**
 * Comparación entre lectura/escritura con y sin buffer.
 */
public class AccesoBuffer {

    private static final String TEXTO =
            "Hola, esto es una prueba\n" +
            "de lectura y escritura\n" +
            "con y sin buffer.\n";

    private static final String RUTA_BASE = "src/main/resources/";
    private static final String RUTA_SIN_BUFFER = RUTA_BASE + "sin_buffer.txt";
    private static final String RUTA_CON_BUFFER = RUTA_BASE + "con_buffer.txt";

    public static void main(String[] args) {
        // Asegurar carpeta resources (sin mensajes)
        File carpeta = new File(RUTA_BASE);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        pruebaSinBuffer();
        System.out.println();
        pruebaConBuffer();
    }

    // --- SIN BUFFER ---
    private static void pruebaSinBuffer() {
        System.out.println("=== PRUEBA SIN BUFFER ===");

        // Escritura sin buffer
        try (OutputStreamWriter escritor = new OutputStreamWriter(new FileOutputStream(RUTA_SIN_BUFFER))) {
            escritor.write(TEXTO);
            System.out.println("Escritura sin buffer realizada");
        } catch (IOException e) {
            System.err.println("Error en escritura sin buffer: " + e.getMessage());
        }

        // Lectura sin buffer
        System.out.println("Lectura sin buffer realizada\nContenido leído:");
        try (InputStreamReader lector = new InputStreamReader(new FileInputStream(RUTA_SIN_BUFFER))) {
            int c;
            while ((c = lector.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException e) {
            System.err.println("Error en lectura sin buffer: " + e.getMessage());
        }
    }

    // --- CON BUFFER ---
    private static void pruebaConBuffer() {
        System.out.println("=== PRUEBA CON BUFFER ===");

        // Escritura con buffer
        try (BufferedWriter escritor = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(RUTA_CON_BUFFER)))) {
            escritor.write(TEXTO);
            System.out.println("Escritura con buffer realizada");
        } catch (IOException e) {
            System.err.println("Error en escritura con buffer: " + e.getMessage());
        }

        // Lectura con buffer
        System.out.println("Lectura con buffer realizada\nContenido leído:");
        try (BufferedReader lector = new BufferedReader(
                new InputStreamReader(new FileInputStream(RUTA_CON_BUFFER)))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.err.println("Error en lectura con buffer: " + e.getMessage());
        }
    }
}
