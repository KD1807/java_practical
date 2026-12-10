import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Practical11 {

    public static void main(String args[]) {

        String fileName = "demo.txt";
        String fileName1 = "demo1.txt";

   
        try {
            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }
        }
        catch (IOException e) {
            System.out.println("Error creating file");
        }

    
        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write("Hello Java Programming!");

            writer.close();

            System.out.println("Data written successfully");
        }
        catch (IOException e) {
            System.out.println("Error writing data");
        }

    
        try {
            FileWriter writer = new FileWriter(fileName, true);

            writer.write("\nFile Handling in Java");

            writer.close();

            System.out.println("Data appended successfully");
        }
        catch (IOException e) {
            System.out.println("Error appending data");
        }

        try {
            FileReader reader = new FileReader(fileName);

            int ch;

            System.out.println("\nFile Contents:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error reading file");
        }

        System.out.println();

        try {
            File file1 = new File(fileName1);

            if (file1.createNewFile()) {
                System.out.println("Second file created successfully");
            } else {
                System.out.println("Second file already exists");
            }
        }
        catch (IOException e) {
            System.out.println("Error creating second file");
        }

       
        File file = new File(fileName);

        System.out.println("\nFile Information:");
        System.out.println("File Name: " + file.getName());
        System.out.println("File Exists: " + file.exists());
        System.out.println("File Size: " + file.length() + " bytes");
        if (file.delete()) {
            System.out.println("\nFile deleted successfully");
        } else {
            System.out.println("\nFailed to delete file");
        }
    }
}
