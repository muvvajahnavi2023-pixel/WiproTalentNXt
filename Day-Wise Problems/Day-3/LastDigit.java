public class LastDigit {

    // Returns the last digit of the given number as a positive number.
    static int lastDigit(int n) {
        int digit = n % 10;
        return Math.abs(digit);
    }

    public static void main(String[] args) {
        System.out.println("lastDigit(197) = " + lastDigit(197));   // 7
        System.out.println("lastDigit(-197) = " + lastDigit(-197)); // 7
        System.out.println("lastDigit(10) = " + lastDigit(10));     // 0
        System.out.println("lastDigit(5) = " + lastDigit(5));       // 5
    }
}
