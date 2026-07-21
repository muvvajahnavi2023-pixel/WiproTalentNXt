import java.util.Scanner;

public class ShortLongShort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string (a):");
        String a = sc.nextLine();
        System.out.println("Enter second string (b):");
        String b = sc.nextLine();

        String shorter, longer;
        if (a.length() <= b.length()) {
            shorter = a;
            longer = b;
        } else {
            shorter = b;
            longer = a;
        }

        String result = shorter + longer + shorter;
        System.out.println(result);

        sc.close();
    }
}
