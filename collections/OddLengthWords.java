import java.util.ArrayList;

public class OddLengthWords {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        
        al.add("Apple");      // 5 odd
        al.add("Banana");     // 6 even
        al.add("Mango");      // 5 odd
        al.add("Orange");     // 6 even
        al.add("Grape");      // 5 odd
        al.add("Pineapple");  // 9 odd
        al.add("Kiwi");       // 4 even
        al.add("Strawberry"); // 10 even
        al.add("Cherry");     // 6 even
        al.add("Peach");      // 5 odd
        
        System.out.println("Words with Odd Length using Lambda:");
        // Lambda with condition
        al.forEach(word -> {
            if(word.length() % 2 != 0){
                System.out.println(word + " -> Length: " + word.length());
            }
        });
    }
}