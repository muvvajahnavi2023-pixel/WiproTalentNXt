import java.util.Scanner;

public class LastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 2 numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        if(lastDigit(a, b))
            System.out.println("true");
        else
            System.out.println("false");
    }
    
    public static boolean lastDigit(int a, int b) {
        return (a % 10) == (b % 10);
    }
}