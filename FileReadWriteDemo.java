import java.io.*;

public class FileReadWriteDemo {

    public static void main(String[] args) {

        try {
            // Writing data to a file
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Welcome to Java File Handling\n");
            writer.write("This file is created using FileWriter\n");
            writer.close();

            System.out.println("Data written to file successfully.");

            // Reading data from the file
            FileReader reader = new FileReader("sample.txt");
            BufferedReader br = new BufferedReader(reader);

            String line;
            System.out.println("\nReading data from file:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
