public class ReverseArray {
    public static void main(String[] args) {
        if (args.length < 4) {
            System.out.println("Please enter 4 integer numbers");
            return;
        }

        int[][] arr = new int[2][2];
        int idx = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = Integer.parseInt(args[idx++]);
            }
        }

        System.out.println("The given array is :");
        printArray(arr);

        // flatten, reverse, and rebuild
        int[] flat = new int[4];
        idx = 0;
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                flat[idx++] = arr[i][j];

        int[] revFlat = new int[4];
        for (int i = 0; i < 4; i++) {
            revFlat[i] = flat[3 - i];
        }

        int[][] reversed = new int[2][2];
        idx = 0;
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                reversed[i][j] = revFlat[idx++];

        System.out.println("The reverse of the array is :");
        printArray(reversed);
    }

    static void printArray(int[][] arr) {
        for (int[] row : arr) {
            StringBuilder sb = new StringBuilder();
            for (int val : row) {
                sb.append(val).append(" ");
            }
            System.out.println(sb.toString().trim());
        }
    }
}
