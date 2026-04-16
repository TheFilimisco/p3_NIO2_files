import java.nio.file.Path;

public class Ex4 {
    public static void main(String[] args) {
        Path pathRoot = Path.of("C:\\Users");

        //Case 1: Match relative path
        Path pathFile = Path.of("subfiles/subfile.txt");
        Path matchPathRelative = pathRoot.resolve(pathFile);
        System.out.println("Path relative: " + matchPathRelative);

        //Case 2: Absolute path
        Path pathAbsolute = Path.of("/usr/local/bin");
        Path matchPathAbsolute = pathRoot.resolve(pathAbsolute);
        System.out.println("Path absolute: " + matchPathAbsolute);

        // CASO 3: Uniendo texto directamente (también funciona con Strings)
        Path resultado3 = pathRoot.resolve("archivo_nuevo.txt");
        System.out.println("Caso 3 (String): " + resultado3);
        // Salida: directorio_padre/archivo_nuevo.txt

    }
}
