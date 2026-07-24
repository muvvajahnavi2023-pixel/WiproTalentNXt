public class IsEven {

    // Returns 2 if the number is even, else returns 1. Zero is treated as Even.
    static int isEven(int n) {
        if (n % 2 == 0) {
            return 2;
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {
        System.out.println("isEven(4) = " + isEven(4));   // 2
        System.out.println("isEven(7) = " + isEven(7));   // 1
        System.out.println("isEven(0) = " + isEven(0));   // 2
        System.out.println("isEven(-8) = " + isEven(-8)); // 2
        System.out.println("isEven(-3) = " + isEven(-3)); // 1
    }
}
