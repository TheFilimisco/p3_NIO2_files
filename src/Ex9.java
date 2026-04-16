import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Ex9 {
    public static void main(String[] args) {

        // Definimos las rutas de los archivos
        Path rutaOrigen = Path.of("0_palabras_todas_no_conjugaciones.txt");
        Path rutaImpares = Path.of("linies_senars.txt");
        Path rutaPares = Path.of("linies_parells.txt");

        // Usamos try-with-resources para gestionar 3 archivos a la vez
        try (
                BufferedReader lector = Files.newBufferedReader(rutaOrigen);
                BufferedWriter escritorImpares = Files.newBufferedWriter(rutaImpares);
                BufferedWriter escritorPares = Files.newBufferedWriter(rutaPares)
        ) {
            String linea;
            int contadorLlamadas = 1; // Empezamos en la línea 1 (impar)

            System.out.println("--- Iniciando lectura y clasificación ---");

            while ((linea = lector.readLine()) != null) {
                // 1. Mostrar por pantalla (como pide el ejercicio)
                System.out.println("Línea " + contadorLlamadas + ": " + linea);

                // 2. Clasificar según sea par o impar
                if (contadorLlamadas % 2 == 0) {
                    // Es PAR
                    escritorPares.write(linea);
                    escritorPares.newLine(); // Añade el salto de línea
                } else {
                    // Es IMPAR
                    escritorImpares.write(linea);
                    escritorImpares.newLine();
                }

                contadorLlamadas++;
            }

            System.out.println("--- Proceso finalizado con éxito ---");

        } catch (IOException e) {
            System.err.println("Error procesando los archivos: " + e.getMessage());
        }
    }
}
