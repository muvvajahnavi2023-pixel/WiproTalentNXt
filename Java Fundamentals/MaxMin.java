public class MaxMin {
    public static void main(String[] args) {
        int[] arr = {12, 45, 3, 67, 23, 89, 1};

        int max = arr[0];
        int min = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
