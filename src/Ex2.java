import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) throws IOException {

        // Files.createDirectory() (El mét-odo estricto)
        // Files.createDirectories() (El mét-odo flexible)


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your path file: ");
        String path = sc.nextLine();

        Path pathFile = Path.of(path);

//        if ( Files.exists(Path.of(path))){
//            System.out.println("Path file exists");
//        } else {
//            System.out.println("Path file does not exist");
//            Files.createDirectories(pathFile);
//        }

        try{
            Path realPath = pathFile.toRealPath();
            System.out.println("RealPath: " + realPath);
        } catch (IOException e){
            System.out.println("Error: " + e.getMessage());
            try {
                Files.createDirectory(pathFile);
            } catch (NoSuchFileException noSuchFileException) {
                System.out.println("Error: " + noSuchFileException.getMessage());
            } catch (FileAlreadyExistsException fileAlreadyExistsException) {
                System.out.println("Error: " + fileAlreadyExistsException.getMessage());
            }
        }
        sc.close();
    }
}
