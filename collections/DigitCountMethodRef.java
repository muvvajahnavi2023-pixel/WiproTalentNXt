interface DigitCountInterface{
    int digitCount(int n);
}

class NumberUtils{
    public static int digitCount(int n){
        int count = 0;
        n = Math.abs(n);
        while(n > 0){
            count++;
            n = n / 10;
        }
        return count == 0 ? 1 : count;
    }
}

public class DigitCountMethodRef {
    public static void main(String[] args) {
        DigitCountInterface di = NumberUtils::digitCount;
        int num = 987654;
        System.out.println("Number of digits in " + num + " = " + di.digitCount(num));
    }
}