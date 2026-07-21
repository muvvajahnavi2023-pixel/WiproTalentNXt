import java.util.HashSet;
import java.util.Iterator;

public class EmployeeNamesSet {
    public static void main(String[] args) {
        HashSet<String> empNames = new HashSet<>();
        
        empNames.add("Ravi");
        empNames.add("Sita");
        empNames.add("Kiran");
        empNames.add("Priya");
        empNames.add("Ravi"); // duplicate will be ignored
        
        System.out.println("Employee Names using Iterator:");
        Iterator<String> itr = empNames.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}