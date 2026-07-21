import java.util.ArrayList;
import java.util.Collections;

public class ReverseWordsLambda {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        
        al.add("Java");
        al.add("Python");
        al.add("C++");
        al.add("HTML");
        al.add("CSS");
        al.add("React");
        al.add("Angular");
        al.add("Spring");
        al.add("Node");
        al.add("SQL");
        
        // Reverse the list
        Collections.reverse(al);
        
        System.out.println("Words in Reverse Order using Lambda:");
        // Lambda to print
        al.forEach(word -> System.out.println(word));
    }
}