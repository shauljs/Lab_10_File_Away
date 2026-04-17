import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.*;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {

        // Prompt for the input and output file names
        Scanner console = new Scanner(System.in);

        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();
            Scanner in = new Scanner(selectedFile);
            System.out.print("Input file: ");
            String inputFileName = console.next();
            System.out.print("Output file: ");
            String outputFileName = console.next();

            // File name
            File inputFile = new File(inputFileName);
            System.out.println("File name: " + inputFileName);

            //Line Count, Word Count, & Character Count
            long lineCount = 0;
            long wordCount = 0;
            long charCount = 0;

            do
            {
                String line = in.nextLine();
                lineCount += line.lines().count();
                in.useDelimiter("[^A-Za-z]+");
                wordCount += line.split("\\s").length;
                charCount += line.length();

            }
            while (in.hasNextLine() && in.hasNext());
            System.out.println("Total Lines: " + lineCount);
            System.out.println("Total Words: " + wordCount);
            System.out.println("Total Characters: " + charCount);

            in.close();
            System.out.close();
        }
    }
}