public class BiggestNumber3x3 {
    public static void main(String[] args) {
        if (args.length < 9) {
            System.out.println("Please enter 9 integer numbers");
            return;
        }

        int[][] arr = new int[3][3];
        int idx = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = Integer.parseInt(args[idx++]);
            }
        }

        System.out.println("The given array is :");
        int biggest = arr[0][0];
        for (int[] row : arr) {
            StringBuilder sb = new StringBuilder();
            for (int val : row) {
                sb.append(val).append(" ");
                if (val > biggest) biggest = val;
            }
            System.out.println(sb.toString().trim());
        }

        System.out.println("The biggest number in the given array is " + biggest);
    }
}
