import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Ex14 {
    public static void main(String[] args) {
        Path directorio = Path.of("mi_carpeta"); // Pon aquí la ruta de una carpeta tuya

        if (Files.exists(directorio)) {
            try (Stream<Path> explorador = Files.walk(directorio)) {

                long tamanoTotalBytes = explorador
                        .filter(Files::isRegularFile) // Descartamos las carpetas, solo sumamos archivos
                        .mapToLong(ruta -> {          // Transformamos la ruta en un número (su tamaño en bytes)
                            try {
                                return Files.size(ruta);
                            } catch (IOException e) {
                                return 0L; // Si un archivo falla (ej. sin permisos), cuenta como 0
                            }
                        })
                        .sum(); // Sumamos todos los números

                System.out.println("Tamaño total: " + (tamanoTotalBytes / 1024 / 1024) + " MB");

            } catch (IOException e) {
                System.err.println("Error explorando: " + e.getMessage());
            }
    }   }
}
