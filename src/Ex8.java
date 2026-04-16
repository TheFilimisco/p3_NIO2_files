import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class Ex8 {
    public static void main(String[] args) {
        // Imagina que esta es la carpeta que quieres destruir, llena de cosas
        Path carpetaABorrar = Path.of("mi_carpeta_llena");

        // 1. Siempre comprobamos si existe primero para evitar errores tontos
        if (!Files.exists(carpetaABorrar)) {
            System.out.println("La carpeta no existe, no hay nada que borrar.");
            return;
        }

        System.out.println("Iniciando el borrado de: " + carpetaABorrar);

        // 2. Usamos un bloque try-with-resources para asegurar que el Stream se cierre
        try (Stream<Path> explorador = Files.walk(carpetaABorrar)) {

            explorador
                    // 3. ¡EL TRUCO MÁGICO! Ordenamos las rutas al revés (reverseOrder).
                    // Al hacerlo al revés, los archivos más profundos quedan de los primeros en la lista,
                    // y la carpeta principal queda la última. ¡Justo lo que necesitamos!
                    .sorted(Comparator.reverseOrder())

                    // 4. Recorremos cada ruta de esa lista invertida y la borramos
                    .forEach(ruta -> {
                        try {
                            Files.delete(ruta);
                            System.out.println("Borrado: " + ruta);
                        } catch (IOException e) {
                            System.out.println("No se pudo borrar: " + ruta + " - Motivo: " + e.getMessage());
                        }
                    });

            System.out.println("¡Carpeta y todo su contenido eliminados con éxito!");

        } catch (IOException e) {
            System.out.println("Error al explorar la carpeta: " + e.getMessage());
        }
    }
}
