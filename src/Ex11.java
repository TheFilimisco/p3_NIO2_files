import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Ex11 {
    public static void main(String[] args) {
       /* Path ruta = Path.of("el_teu_fitxer.txt");

        if (Files.exists(ruta)) {
            try {
                // 1. Obtenir mida en bytes
                long bytes = Files.size(ruta);
                System.out.println("Mida: " + formatarMida(bytes));

                // 2. Obtenir data de modificació
                FileTime temps = Files.getLastModifiedTime(ruta);
                System.out.println("Última modificació: " + formatarData(temps));

            } catch (IOException e) {
                System.err.println("Error en llegir atributs: " + e.getMessage());
            }
        } else {
            System.out.println("El fitxer no existeix.");
        }*/


    }
    // Mètode per fer la mida llegible (Bytes, KB, MB...)
    private static String formatarMida(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String unitat = "KMGTPE".charAt(exp-1) + "B";
        return String.format("%.2f %s", bytes / Math.pow(1024, exp), unitat);
    }

    // Mètode per formatar la data
    private static String formatarData(FileTime fileTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return sdf.format(new Date(fileTime.toMillis()));
    }
}
