import java.util.ArrayList;
import java.util.StringJoiner;

public class StringJoinerNames {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        StringJoiner sj = new StringJoiner(", ", "{", "}");
        for (String name : names) {
            sj.add(name);
        }

        System.out.println(sj.toString());
    }
}
