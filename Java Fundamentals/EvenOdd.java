public class EvenOdd {
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(evenOdd(new int[]{1, 0, 1, 0, 0, 1, 1}))); // [0,0,0,1,1,1,1]
        System.out.println(java.util.Arrays.toString(evenOdd(new int[]{3, 3, 2})));               // [2,3,3]
        System.out.println(java.util.Arrays.toString(evenOdd(new int[]{2, 2, 2})));               // [2,2,2]
    }

    static int[] evenOdd(int[] arr) {
        int[] result = new int[arr.length];
        int idx = 0;
        for (int num : arr) {
            if (num % 2 == 0) result[idx++] = num;
        }
        for (int num : arr) {
            if (num % 2 != 0) result[idx++] = num;
        }
        return result;
    }
}
