public class MathOperation {

    static double computeAverage(int[] numbers) throws ArithmeticException {
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return (double) sum / numbers.length;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 5) {
                throw new IllegalArgumentException(
                        "Exactly 5 integers must be passed as command line arguments.");
            }

            int[] numbers = new int[5];
            for (int i = 0; i < args.length; i++) {
                numbers[i] = Integer.parseInt(args[i]);
            }

            int sum = 0;
            for (int n : numbers) {
                sum += n;
            }

            double average = computeAverage(numbers);

            System.out.println("Sum = " + sum);
            System.out.println("Average = " + average);

        } catch (NumberFormatException e) {
            System.out.println("Error: All command line arguments must be valid integers.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Arithmetic exception occurred - " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
