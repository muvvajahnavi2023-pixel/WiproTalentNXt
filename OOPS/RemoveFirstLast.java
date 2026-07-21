import java.util.Scanner;

public class RemoveFirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        String result;
        if (input.length() >= 2) {
            result = input.substring(1, input.length() - 1);
        } else {
            result = "";
        }

        System.out.println(result);

        sc.close();
    }
}
