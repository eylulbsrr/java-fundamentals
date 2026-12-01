import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Main <number of vectors>");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("The number of vectors must be an integer.");
            return;
        }
        if (count < 1) {
            System.out.println("The number of vectors must be at least 1.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        boolean done = false;
        while (!done) {
            List<double[]> vectors = new ArrayList<>();
            for (int i = 1; i <= count; i++) {
                System.out.print("Vector " + i + ": ");
                vectors.add(parseVector(scanner.nextLine()));
            }
            try {
                double[] sum = VectorAdder.add(vectors);
                System.out.println("Sum: " + Arrays.toString(sum));
                done = true;
            } catch (DifferentVectorsLengthsException e) {
                int[] lengths = e.getLengths();
                for (int i = 0; i < lengths.length; i++) {
                    System.out.println("The length of vector " + (i + 1) + " is " + lengths[i] + ".");
                }
                System.out.println("Please enter the vectors again.");
            }
        }
    }

    private static double[] parseVector(String line) {
        String[] parts = line.split(",");
        double[] values = new double[parts.length];
        int size = 0;
        for (String part : parts) {
            try {
                values[size] = Double.parseDouble(part.trim());
                size++;
            } catch (NumberFormatException e) {
                // not a number, skip it
            }
        }
        return Arrays.copyOf(values, size);
    }
}
