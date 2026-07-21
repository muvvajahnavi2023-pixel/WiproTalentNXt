import java.util.Scanner;

public class RemoveAroundStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string containing '*':");
        String input = sc.nextLine();

        int starIndex = input.indexOf('*');

        if (starIndex == -1) {
            System.out.println(input);
        } else {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                if (i == starIndex - 1 || i == starIndex || i == starIndex + 1) {
                    continue; // skip char left of *, the * itself, and char right of *
                }
                result.append(input.charAt(i));
            }
            System.out.println(result.toString());
        }

        sc.close();
    }
}
