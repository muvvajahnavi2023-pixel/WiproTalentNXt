import java.util.Scanner;

public class FirstHalf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        String result = null;

        if (input.length() % 2 == 0) {
            result = input.substring(0, input.length() / 2);
        }

        System.out.println(result);

        sc.close();
    }
}
