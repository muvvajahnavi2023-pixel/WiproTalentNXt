import java.util.*;
import java.util.function.Consumer;

public class WordReverser {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>(Arrays.asList(
            "java", "python", "code", "wipro", "talent", "next", "stream", "full", "stack", "hello"
        ));
        
        Consumer<ArrayList<String>> reverseWords = list -> {
            for(int i = 0; i < list.size(); i++) {
                String reversed = new StringBuilder(list.get(i)).reverse().toString();
                list.set(i, reversed); // same ArrayList ni update chestunnam
            }
        };
        
        reverseWords.accept(words);
        System.out.println(words);
    }
}