import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reverse = 0;
        
        while(num!= 0) {
            int digit = num % 10; // last digit
            reverse = reverse * 10 + digit; // reverse lo add cheyyadam
            num = num / 10; // last digit remove
        }
        
        System.out.println("Reversed: " + reverse);
    }
}