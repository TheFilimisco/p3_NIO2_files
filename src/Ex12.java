import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class Ex12 {
    public static void main(String[] args) {
        Path origen = Path.of("mi_carpeta_origen");
        Path destino = Path.of("mi_carpeta_destino");

        try {
            copiarRecursivo(origen, destino);
            System.out.println("¡Copia completada con éxito!");
        } catch (IOException e) {
            System.err.println("Error al copiar: " + e.getMessage());
        }

    }
    public static void copiarRecursivo(Path source, Path target) throws IOException {
        // 1. Copiamos el archivo o creamos la carpeta actual
        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);

        // 2. Si es un directorio, miramos qué hay dentro usando programación funcional
        if (Files.isDirectory(source)) {
            // Usamos try-with-resources para cerrar el Stream al terminar
            try (Stream<Path> contenido = Files.list(source)) {
                contenido.forEach(rutaHijo -> {
                    try {
                        // Calculamos la ruta destino del hijo y volvemos a llamar a la función
                        Path destinoHijo = target.resolve(source.relativize(rutaHijo));
                        copiarRecursivo(rutaHijo, destinoHijo);
                    } catch (IOException e) {
                        System.err.println("Error copiando el hijo: " + e.getMessage());
                    }
                });
            }
        }
    }
}
