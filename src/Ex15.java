import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Ex15 {
    public static void main(String[] args) {
        Path directorioBase = Path.of("C:/Users/TuUsuario/Documents"); // Cambia esta ruta
        String prefijoBuscado = "java_"; // El texto con el que debe empezar el archivo

        System.out.println("Buscando archivos que empiecen por: '" + prefijoBuscado + "'...");

        // Los parámetros de find son: (rutaBase, profundidadMáxima, condición)
        try (Stream<Path> resultados = Files.find(
                directorioBase,
                Integer.MAX_VALUE, // Queremos que busque en todas las subcarpetas sin límite
                (ruta, atributos) -> {
                    // La condición: Tiene que ser un archivo normal Y su nombre debe empezar por el prefijo
                    boolean esArchivo = atributos.isRegularFile();
                    boolean empiezaPor = ruta.getFileName().toString().toLowerCase().startsWith(prefijoBuscado);
                    return esArchivo && empiezaPor;
                }
        )) {

            // Procesamos los resultados que nos devuelve el Stream
            resultados.forEach(rutaEncontrada ->
                    System.out.println("¡Encontrado!: " + rutaEncontrada)
            );

        } catch (IOException e) {
            System.err.println("Error en la búsqueda: " + e.getMessage());
        }
    }
}
