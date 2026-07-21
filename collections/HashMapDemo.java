import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        
        map.put("Name", "Ravi");
        map.put("City", "Nagpur");
        map.put("Course", "Java");
        
        // a) Check if particular key exists
        System.out.println("Does key 'City' exist? " + map.containsKey("City"));
        System.out.println("Does key 'Age' exist? " + map.containsKey("Age"));
        
        // b) Check if particular value exists
        System.out.println("Does value 'Java' exist? " + map.containsValue("Java"));
        System.out.println("Does value 'Python' exist? " + map.containsValue("Python"));
        
        // c) Use Iterator to loop through the map
        System.out.println("\nLooping using Iterator:");
        Iterator<Map.Entry<String, String>> itr = map.entrySet().iterator();
        while(itr.hasNext()){
            Map.Entry<String, String> entry = itr.next();
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}