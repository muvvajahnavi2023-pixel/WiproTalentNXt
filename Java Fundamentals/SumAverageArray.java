import java.util.Arrays;

/*
 * Problem 1 (S): Write a program to initialize an integer array and print
 * the sum and average of the array.
 */
public class SumAverageArray {

    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 56, 9, 31};

        System.out.println("Array: " + Arrays.toString(numbers));

        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        double average = (double) sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}
