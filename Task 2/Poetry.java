import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Formatter;

/*
 * This program reads from encodedPoem.txt,
 * converts vowels to uppercase,
 * and writes the result to capitalVowels.txt.
 */
public class Poetry {

  public static void main(String[] args) {

    try {
      // Open input file
      File inputFile = new File("encodedPoem.txt");
      Scanner reader = new Scanner(inputFile);

      // Create output file
      Formatter writer = new Formatter("capitalVowels.txt");

      // Read each line
      while (reader.hasNextLine()) {
        String line = reader.nextLine();

        String modifiedLine = "";

        // Loop through each character
        for (int i = 0; i < line.length(); i++) {
          char ch = line.charAt(i);

          // Check if vowel
          if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            modifiedLine += Character.toUpperCase(ch);
          } else {
            modifiedLine += ch;
          }
        }

        // Write to file
        writer.format("%s%n", modifiedLine);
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
