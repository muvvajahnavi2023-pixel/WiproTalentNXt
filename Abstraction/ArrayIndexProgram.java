import java.util.Scanner;

public class ArrayIndexProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter the number of elements in the array");
            int size = Integer.parseInt(sc.nextLine().trim());

            int[] arr = new int[size];

            System.out.println("Enter the elements in the array");
            for (int i = 0; i < size; i++) {
                arr[i] = Integer.parseInt(sc.nextLine().trim());
            }

            System.out.println("Enter the index of the array element you want to access");
            int index = Integer.parseInt(sc.nextLine().trim());

            int value = arr[index];
            System.out.println("The array element at index " + index + " = " + value);
            System.out.println("The array element successfully accessed");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array Index Out Of Bounds. Please enter a valid index.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter valid integer values.");
        } finally {
            sc.close();
        }
    }
}
