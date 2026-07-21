import java.util.Scanner;

public class NRepetitions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();
        System.out.println("Enter n:");
        int n = Integer.parseInt(sc.nextLine().trim());

        String lastN = input.substring(input.length() - n);

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            result.append(lastN);
        }

        System.out.println(result.toString());

        sc.close();
    }
}
