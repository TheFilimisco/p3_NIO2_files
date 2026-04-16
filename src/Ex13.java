import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Ex13 {
    public static void main(String[] args) {
        Path rutaArchivo = Path.of("0_palabras_todas_no_conjugaciones.txt");

        if (!Files.exists(rutaArchivo)) return;

        // Abrimos el Stream en el try(). ¡Súper importante para liberar el archivo después!
        try (Stream<String> lineas = Files.lines(rutaArchivo)) {

            // Programación funcional pura: cogemos las líneas,
            // filtramos las que empiecen por "a" (por ejemplo),
            // y las imprimimos. ¡Todo sin cargar el archivo entero en memoria!
            lineas
                    .filter(linea -> linea.toLowerCase().startsWith("a"))
                    .limit(10) // Solo mostramos las 10 primeras para no saturar la pantalla
                    .forEach(System.out::println);

        } catch (IOException e) {
            System.err.println("Error de lectura: " + e.getMessage());
        }
    }
}
