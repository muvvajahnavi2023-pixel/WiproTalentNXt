import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class public class FilterNegativeEven {
{
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(-4);
        al.add(7);
        al.add(-8);
        al.add(3);
        al.add(-12);
        al.add(5);
        
        List<Integer> result = al.stream()
            .filter(n -> n < 0 && n % 2 == 0)
            .collect(Collectors.toList());
            
        System.out.println(result);
    }
}