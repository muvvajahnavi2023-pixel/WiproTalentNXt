public class WithoutTen {
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(withoutTen(new int[]{1, 10, 10, 2}))); // [1, 2, 0, 0]
        System.out.println(java.util.Arrays.toString(withoutTen(new int[]{10, 2, 10})));     // [2, 0, 0]
        System.out.println(java.util.Arrays.toString(withoutTen(new int[]{1, 99, 10})));     // [1, 99, 0]
    }

    static int[] withoutTen(int[] arr) {
        int[] result = new int[arr.length]; // defaults to 0
        int idx = 0;
        for (int num : arr) {
            if (num != 10) {
                result[idx++] = num;
            }
        }
        return result;
    }
}
