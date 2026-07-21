import java.util.Scanner;

public class Binary8Bit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        String binary = Integer.toBinaryString(num);
        
        // 8 digits ki pad cheyadam kosam
        String result = String.format("%8s", binary).replace(' ', '0');
        
        System.out.println(result);
        sc.close();
    }
}