public class SumOfLastDigits {

    // Returns the sum of the last digits of input1 and input2.
    // The sign of the input numbers is ignored.
    static int addLastDigits(int input1, int input2) {
        int lastDigit1 = Math.abs(input1 % 10);
        int lastDigit2 = Math.abs(input2 % 10);
        return lastDigit1 + lastDigit2;
    }

    public static void main(String[] args) {
        System.out.println("addLastDigits(267, 154) = " + addLastDigits(267, 154));     // 11
        System.out.println("addLastDigits(267, -154) = " + addLastDigits(267, -154));   // 11
        System.out.println("addLastDigits(-267, 154) = " + addLastDigits(-267, 154));   // 11
        System.out.println("addLastDigits(-267, -154) = " + addLastDigits(-267, -154)); // 11
    }
}
