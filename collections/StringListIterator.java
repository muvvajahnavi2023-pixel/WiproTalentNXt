import java.util.ArrayList;
import java.util.Iterator;

public class StringListIterator {
    ArrayList<String> list;
    
    public StringListIterator(){
        list = new ArrayList<>();
    }
    
    public void addString(String s){
        list.add(s);
    }
    
    // printAll method using Iterator
    public void printAll(){
        System.out.println("Printing using Iterator:");
        Iterator<String> itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
    
    public static void main(String[] args) {
        StringListIterator obj = new StringListIterator();
        obj.addString("Java");
        obj.addString("Python");
        obj.addString("C++");
        obj.addString("JavaScript");
        
        obj.printAll();
    }
}