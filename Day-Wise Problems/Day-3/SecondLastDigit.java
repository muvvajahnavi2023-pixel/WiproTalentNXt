public class SecondLastDigit {

    // Returns the second last digit (tens place) of the given number as a
    // positive number. Returns -1 if the number is a single digit number.
    static int secondLastDigit(int n) {
        n = Math.abs(n);
        if (n < 10) {
            return -1;
        }
        return (n / 10) % 10;
    }

    public static void main(String[] args) {
        System.out.println("secondLastDigit(197) = " + secondLastDigit(197));   // 9
        System.out.println("secondLastDigit(-197) = " + secondLastDigit(-197)); // 9
        System.out.println("secondLastDigit(5) = " + secondLastDigit(5));       // -1
        System.out.println("secondLastDigit(-5) = " + secondLastDigit(-5));     // -1
    }
}
