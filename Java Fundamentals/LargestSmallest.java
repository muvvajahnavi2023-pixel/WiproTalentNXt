public class LargestSmallest {
    public static void main(String[] args) {
        int[] arr = {34, 12, 89, 5, 67, 23, 90, 1};

        int[] sorted = arr.clone();
        java.util.Arrays.sort(sorted);
        int n = sorted.length;

        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("Largest 2 numbers: " + sorted[n - 1] + ", " + sorted[n - 2]);
        System.out.println("Smallest 2 numbers: " + sorted[0] + ", " + sorted[1]);
    }
}
