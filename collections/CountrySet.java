import java.util.HashSet;
import java.util.Iterator;

public class CountrySet {
    HashSet<String> H1; // instance variable
    
    public CountrySet(){
        H1 = new HashSet<>();
    }
    
    // Method to save country and return HashSet
    public HashSet<String> saveCountryNames(String countryName){
        H1.add(countryName);
        return H1;
    }
    
    // Method to get country if exists else null
    public String getCountry(String countryName){
        Iterator<String> itr = H1.iterator();
        while(itr.hasNext()){
            String c = itr.next();
            if(c.equals(countryName)){
                return c;
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        CountrySet obj = new CountrySet();
        
        obj.saveCountryNames("India");
        obj.saveCountryNames("USA");
        obj.saveCountryNames("UK");
        obj.saveCountryNames("Japan");
        
        System.out.println("HashSet: " + obj.H1);
        
        System.out.println("\nSearch India: " + obj.getCountry("India"));
        System.out.println("Search Australia: " + obj.getCountry("Australia"));
    }
}