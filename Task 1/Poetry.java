import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Formatter;

/*
 * This program reads a poem from poem.txt,
 * processes each line, and writes it to encodedPoem.txt.
 */
public class Poetry {

  public static void main(String[] args) {

    try {
      // Open input file
      File inputFile = new File("poem.txt");
      Scanner reader = new Scanner(inputFile);

      // Create output file
      Formatter writer = new Formatter("encodedPoem.txt");

      int lineNumber = 1;

      // Read each line from the file
      while (reader.hasNextLine()) {
        String line = reader.nextLine();

        // Modify line (convert to uppercase + add line numbers)
        String modifiedLine = lineNumber + ": " + line.toUpperCase();

        // Write to output file
        writer.format("%s%n", modifiedLine);

        lineNumber++;
      }

      // Close files
      reader.close();
      writer.close();

      System.out.println("File processed successfully.");

    } catch (FileNotFoundException e) {
      System.out.println("Error: File not found.");
    }
  }
}
