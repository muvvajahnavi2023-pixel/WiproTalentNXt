import java.util.Scanner;

public class ConcatenateLowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string:");
        String a = sc.nextLine();
        System.out.println("Enter second string:");
        String b = sc.nextLine();

        String result;

        if (!a.isEmpty() && !b.isEmpty()
                && Character.toLowerCase(a.charAt(a.length() - 1)) == Character.toLowerCase(b.charAt(0))) {
            // last char of a matches first char of b -> omit one of the duplicate characters
            result = a + b.substring(1);
        } else {
            result = a + " " + b;
        }

        System.out.println(result.toLowerCase());

        sc.close();
    }
}
