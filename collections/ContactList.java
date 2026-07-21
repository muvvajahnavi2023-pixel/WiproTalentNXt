import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ContactList {
    HashMap<String, String> contactMap; // Changed Integer -> String
    
    public ContactList(){
        contactMap = new HashMap<>();
    }
    
    public void addContact(String name, String phone){
        contactMap.put(name, phone);
    }
    
    public static void main(String[] args) {
        ContactList obj = new ContactList();
        obj.addContact("Ravi", "9876543210");
        obj.addContact("Sita", "9123456789");
        obj.addContact("Kiran", "9988776655");
        
        // a) Check if particular key exists
        System.out.println("Does 'Ravi' exist? " + obj.contactMap.containsKey("Ravi"));
        System.out.println("Does 'Arjun' exist? " + obj.contactMap.containsKey("Arjun"));
        
        // b) Check if particular value exists
        System.out.println("Does 9123456789 exist? " + obj.contactMap.containsValue("9123456789"));
        
        // c) Use Iterator to loop through map
        System.out.println("\nContact List:");
        Iterator<Map.Entry<String, String>> itr = obj.contactMap.entrySet().iterator();
        while(itr.hasNext()){
            Map.Entry<String, String> entry = itr.next();
            System.out.println("Name: " + entry.getKey() + ", Phone: " + entry.getValue());
        }
    }
}