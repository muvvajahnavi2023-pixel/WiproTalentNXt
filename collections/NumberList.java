import java.util.ArrayList;

public class NumberList {
    public static void main(String[] args) {
        ArrayList<Number> numbers = new ArrayList<>(); // only numbers allowed
        
        numbers.add(10);        // int -> auto boxing to Integer
        numbers.add(20.5f);     // float
        numbers.add(30.99);     // double
        numbers.add(100L);      // long
        
        System.out.println("Numbers List:");
        for(Number n : numbers){
            System.out.println(n + " -> Type: " + n.getClass().getSimpleName());
        }
        
        // numbers.add("Hello"); // Error: String not allowed
    }
}