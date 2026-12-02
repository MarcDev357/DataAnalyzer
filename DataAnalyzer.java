import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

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
                double[] values = readValues(fileName);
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

    private static double[] readValues(String fileName) throws IOException
    {
        try (Scanner fileInput = new Scanner(new File(fileName)))
        {
            // The first number tells us how many data values to read.
            int valueCount = fileInput.nextInt();
            if (valueCount < 0)
            {
                throw new IOException("The value count cannot be negative.");
            }

            double[] values = new double[valueCount];
            for (int index = 0; index < values.length; index++)
            {
                values[index] = fileInput.nextDouble();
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
