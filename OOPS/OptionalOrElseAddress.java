import java.util.Optional;
import java.util.Scanner;

public class OptionalOrElseAddress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter address (press Enter to leave blank / null):");
        String input = sc.nextLine();

        String address = input.isEmpty() ? null : input;

        Optional<String> optionalAddress = Optional.ofNullable(address);
        System.out.println(optionalAddress.orElse("India"));

        sc.close();
    }
}
