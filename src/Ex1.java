import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your path file: ");
        String path = sc.nextLine();

        Path pathFile = Path.of(path);

        if ( Files.exists(Path.of(path))){
            System.out.println("Path file exists");
        } else {
            System.out.println("Path file does not exist");
        }

        try{
            Path realPath = pathFile.toRealPath();
            System.out.println("RealPath: " + realPath);
        } catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
