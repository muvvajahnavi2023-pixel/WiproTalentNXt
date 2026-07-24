public class IsOdd {

    // Returns 2 if the number is odd, else returns 1. Zero is NOT treated as Odd.
    static int isOdd(int n) {
        if (n != 0 && n % 2 != 0) {
            return 2;
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {
        System.out.println("isOdd(7) = " + isOdd(7));    // 2
        System.out.println("isOdd(4) = " + isOdd(4));    // 1
        System.out.println("isOdd(0) = " + isOdd(0));    // 1
        System.out.println("isOdd(-3) = " + isOdd(-3));  // 2
        System.out.println("isOdd(-8) = " + isOdd(-8));  // 1
    }
}
