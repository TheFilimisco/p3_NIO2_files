import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class Ex10 {
    public static void main(String[] args) {

        Path rutaOrigen = Path.of("0_palabras_todas_no_conjugaciones.txt");
        Path rutaDestino = Path.of("0_palabras_todas_no_conjugaciones_RANDOM.txt");

        try {
            // 1. Leemos todas las líneas a una lista
            System.out.println("Leyendo el archivo...");
            List<String> palabras = Files.readAllLines(rutaOrigen);

            // 2. Desordenamos la lista de manera aleatoria
            System.out.println("Desordenando las palabras...");
            Collections.shuffle(palabras);

            // 3. Escribimos la lista desordenada al nuevo archivo
            System.out.println("Escribiendo el nuevo archivo...");
            Files.write(rutaDestino, palabras);

            System.out.println("¡Proceso finalizado! El archivo RANDOM se ha creado.");

        } catch (IOException e) {
            System.out.println("Error en el proceso: " + e.getMessage());
        }

    }
}
