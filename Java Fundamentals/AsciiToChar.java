public class AsciiToChar {
    public static void main(String[] args) {
        int[] arr = {72, 101, 108, 108, 111}; // "Hello"

        for (int code : arr) {
            System.out.print((char) code);
        }
        System.out.println();
    }
}
