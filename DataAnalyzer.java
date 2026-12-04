import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * CSC262 Module 4, Problem 2
 * Adapted from the Chapter 7 DataAnalyzer example.
 */
public class DataAnalyzer
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        while (true)
        {
            System.out.print("Please enter the file name: ");
            if (!keyboard.hasNextLine())
            {
                return;
            }

            String fileName = keyboard.nextLine().trim();

            try
            {
                // Modified code to take an ArrayList instead of an Array
                ArrayList<Double> values = readValues(fileName);
                double total = 0.0;

                for (double value : values)
                {
                    total += value;
                }

                System.out.println("The sum is " + total);
                return;
            }
            catch (FileNotFoundException exception)
            {
                System.out.println("File not found.");
            }
            catch (NoSuchElementException exception)
            {
                System.out.println("File contents invalid.");
            }
            catch (IOException exception)
            {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static ArrayList<Double> readValues(String fileName) throws IOException
    {
        try (Scanner fileInput = new Scanner(new File(fileName)))
        {
            // The first number tells us how many data values to read.
            int valueCount = fileInput.nextInt();
            if (valueCount < 0)
            {
                throw new IOException("The value count cannot be negative.");
            }

            ArrayList<Double> values = new ArrayList<>();
            for (int index = 0; index < valueCount; index++)
            {
                values.add(fileInput.nextDouble());
            }

            // Check for extra data after reading the declared number of values.
            if (fileInput.hasNext())
            {
                throw new IOException("End of file expected.");
            }

            return values;
        }
    }
}
