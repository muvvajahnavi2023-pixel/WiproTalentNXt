import java.util.*;
import java.util.function.Function;

public class SumCalculator {
    public static int calculateSum(ArrayList<Integer> list, Function<ArrayList<Integer>, Integer> func) {
        return func.apply(list);
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5,10,15,20,25,30,35,40,45,50));
        int total = calculateSum(numbers, l -> {
            int sum = 0; for(int n : l) sum += n; return sum;
        });
        System.out.println("Total Sum: " + total);
    }
}