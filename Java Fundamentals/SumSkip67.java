public class SumSkip67 {
    public static void main(String[] args) {
        System.out.println(sumSkip(new int[]{10, 3, 6, 1, 2, 7, 9})); // expected 22
        System.out.println(sumSkip(new int[]{7, 1, 2, 3, 6}));        // expected 19
        System.out.println(sumSkip(new int[]{1, 6, 4, 7, 9}));        // expected 10
    }

    static int sumSkip(int[] arr) {
        int sum = 0;
        int i = 0;
        while (i < arr.length) {
            if (arr[i] == 6) {
                int j = i + 1;
                boolean found7 = false;
                while (j < arr.length) {
                    if (arr[j] == 7) {
                        found7 = true;
                        break;
                    }
                    j++;
                }
                if (found7) {
                    // skip everything from the 6 through the 7 (inclusive)
                    i = j + 1;
                    continue;
                }
            }
            sum += arr[i];
            i++;
        }
        return sum;
    }
}
