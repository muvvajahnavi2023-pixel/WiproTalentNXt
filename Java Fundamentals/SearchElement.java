public class SearchElement {
    public static void main(String[] args) {
        int[] arr = {1, 4, 34, 56, 7};

        System.out.println(search(arr, 90)); // expected -1
        System.out.println(search(arr, 56)); // expected 3
    }

    static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
