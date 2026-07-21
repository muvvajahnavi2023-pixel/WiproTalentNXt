import java.util.TreeSet;
import java.util.Iterator;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        
        ts.add("Zebra");
        ts.add("Apple");
        ts.add("Mango");
        ts.add("Banana");
        
        System.out.println("Original TreeSet Sorted: " + ts);
        
        // a) Reverse the elements
        System.out.println("\nReversed Order:");
        Iterator<String> itrDesc = ts.descendingIterator();
        while(itrDesc.hasNext()){
            System.out.println(itrDesc.next());
        }
        
        // b) Iterate using Iterator
        System.out.println("\nIterate using Iterator:");
        Iterator<String> itr = ts.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        
        // c) Check if element exists
        System.out.println("\nDoes 'Mango' exist? " + ts.contains("Mango"));
        System.out.println("Does 'Orange' exist? " + ts.contains("Orange"));
    }
}