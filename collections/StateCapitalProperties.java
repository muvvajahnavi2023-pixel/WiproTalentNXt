import java.util.Properties;
import java.util.Iterator;
import java.util.Set;

public class StateCapitalProperties {
    public static void main(String[] args) {
        Properties prop = new Properties();
        
        // Add States and Capitals
        prop.put("Maharashtra", "Mumbai");
        prop.put("Karnataka", "Bangalore");
        prop.put("Tamil Nadu", "Chennai");
        prop.put("Telangana", "Hyderabad");
        
        System.out.println("States and Capitals:");
        
        // Use Iterator to list all elements
        Set<String> keys = prop.stringPropertyNames();
        Iterator<String> itr = keys.iterator();
        
        while(itr.hasNext()){
            String state = itr.next();
            System.out.println("State: " + state + " -> Capital: " + prop.getProperty(state));
        }
    }
}