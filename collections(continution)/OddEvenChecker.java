import java.util.*;
import java.util.function.Consumer;

public class OddEvenChecker {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        
        Consumer<Integer> checkOddEven = num -> {
            if(num % 2 == 0)
                System.out.println(num + " even");
            else
                System.out.println(num + " odd");
        };
        
        numbers.forEach(checkOddEven); // ArrayList.forEach() uses Consumer
    }
}