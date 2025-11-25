
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileExceptionExample {
    public static void main(String[] args) {

        try {
            File file = new File("data.txt");   // file may not exist
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            System.out.println("Details: " + e.getMessage());
        }
    }
}
