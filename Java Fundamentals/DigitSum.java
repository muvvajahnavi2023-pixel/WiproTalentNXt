import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0;
        
        while(num > 0) {
            int digit = num % 10;  // last digit teesadam
            sum = sum + digit;
            num = num / 10;        // last digit remove cheyyadam
        }
        
        System.out.println("Sum: " + sum);
    }
}