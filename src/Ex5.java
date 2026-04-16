import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your source path: ");
        String inputSourcePath = sc.nextLine();
        Path sourcePath = Path.of(inputSourcePath);
        if (!Files.isDirectory(sourcePath)) {
            System.out.println("Path is not a directory");
            sc.close();
            return;
        }
        try {
            Path rootPath = sourcePath.getParent();
            if (rootPath == null) {
                rootPath = Path.of("");
            }
            Path backupDir = rootPath.resolve("backup");
            Files.createDirectories(backupDir);
            Path targetPath = backupDir.resolve(sourcePath.getFileName());
            System.out.println("Target path: " + targetPath);
            Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Target path copied: " + targetPath);
        } catch (FileAlreadyExistsException e) {
            System.out.println("Path file already exists");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
