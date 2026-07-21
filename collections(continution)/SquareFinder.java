import java.util.*;
import java.util.function.Predicate;

public class SquareFinder {
    public static ArrayList<Integer> findSquares(ArrayList<Integer> list, Predicate<Integer> condition) {
        ArrayList<Integer> squares = new ArrayList<>();
        for(int num : list) if(condition.test(num)) squares.add(num);
        return squares;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> data = new ArrayList<>(Arrays.asList(1,4,7,9,11,16,18,36,50,64));
        Predicate<Integer> isSquare = n -> {
            int root = (int)Math.sqrt(n);
            return root * root == n;
        };
        System.out.println(findSquares(data, isSquare));
    }
}