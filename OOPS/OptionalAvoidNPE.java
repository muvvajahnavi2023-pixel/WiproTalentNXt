import java.util.Optional;

public class OptionalAvoidNPE {
    public static void main(String[] args) {
        String[] names = new String[5];

        // Wrap the possibly-null element in an Optional to avoid NullPointerException
        Optional<String> optionalName = Optional.ofNullable(names[0]);

        int length = optionalName.map(String::length).orElse(0);
        System.out.println("Length: " + length);
    }
}
