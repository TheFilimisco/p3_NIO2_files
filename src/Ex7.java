import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Ex7 {
    public static void main(String[] args) {
/*        // Asegúrate de tener un archivo llamado "hola.txt" creado para probar esto
        Path sourcePath = Path.of("src/files/file.txt");

        // Comprobamos que el archivo existe antes de intentar leerlo
        if (Files.exists(sourcePath)) {
            try {
                System.out.println("--- Contenido del archivo ---");

                // Magia aquí: copiamos del archivo directamente a la pantalla
                Files.copy(sourcePath, System.out);

                System.out.println("\n-----------------------------");
            } catch (IOException e) {
                System.out.println("Error al leer el archivo: " + e.getMessage());
            }
        } else {
            System.out.println("El archivo no existe.");
        }

        */


        Path targetPath = Path.of("teclado_salida.txt");

        System.out.println("Escribe lo que quieras guardar en el archivo.");
        System.out.println("Para terminar y guardar:");
        System.out.println("- En Windows: Pulsa 'Ctrl + Z' y luego 'Enter'.");
        System.out.println("- En Mac/Linux: Pulsa 'Ctrl + D'.");
        System.out.println("-------------------------------------------------");

        try {
            // Magia aquí: copiamos todo lo que entre por el teclado hacia el archivo.
            // Usamos REPLACE_EXISTING por si ejecutas el programa varias veces, para que sobreescriba el archivo anterior.
            Files.copy(System.in, targetPath, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("¡Texto guardado exitosamente en " + targetPath + "!");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

    }
}
