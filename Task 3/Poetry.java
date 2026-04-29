import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Formatter;

/*
 * This program reads from capitalVowels.txt,
 * reverses each line, converts vowels back to lowercase,
 * and writes the result to reversePoem.txt.
 */
public class Poetry {

  public static void main(String[] args) {

    try {
      // Open input file
      File inputFile = new File("capitalVowels.txt");
      Scanner reader = new Scanner(inputFile);

      // Create output file
      Formatter writer = new Formatter("reversePoem.txt");

      // Read each line
      while (reader.hasNextLine()) {
        String line = reader.nextLine();

        // Step 1: reverse the line
        String reversed = "";
        for (int i = line.length() - 1; i >= 0; i--) {
          reversed += line.charAt(i);
        }

        // Step 2: convert vowels back to lowercase
        String decoded = "";

        for (int i = 0; i < reversed.length(); i++) {
          char ch = reversed.charAt(i);

          if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            decoded += Character.toLowerCase(ch);
          } else {
            decoded += ch;
          }
        }

        // Write to file
        writer.format("%s%n", decoded);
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
