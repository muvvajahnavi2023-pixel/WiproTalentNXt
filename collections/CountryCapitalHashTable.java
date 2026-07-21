import java.util.Hashtable;
import java.util.ArrayList;
import java.util.Map;

public class CountryCapitalHashtable { // class name
    Hashtable<String, String> M1;
    
    public CountryCapitalHashtable(){
        M1 = new Hashtable<>();
    }
    
    public Hashtable<String, String> saveCountryCapital(String countryName, String capital){
        M1.put(countryName, capital);
        return M1;
    }
    
    public String getCapital(String countryName){
        return M1.get(countryName);
    }
    
    public String getCountry(String capitalName){
        for(Map.Entry<String, String> entry : M1.entrySet()){
            if(entry.getValue().equals(capitalName)){
                return entry.getKey();
            }
        }
        return null;
    }
    
    public Hashtable<String, String> swapKeyValue(){
        Hashtable<String, String> M2 = new Hashtable<>();
        for(Map.Entry<String, String> entry : M1.entrySet()){
            M2.put(entry.getValue(), entry.getKey());
        }
        return M2;
    }
    
    public ArrayList<String> getAllCountries(){
        return new ArrayList<>(M1.keySet());
    }
    
    public static void main(String[] args) {
        CountryCapitalHashtable obj = new CountryCapitalHashtable();
        obj.saveCountryCapital("India", "Delhi");
        obj.saveCountryCapital("Japan", "Tokyo");
        obj.saveCountryCapital("USA", "Washington");
        
        System.out.println("Hashtable: " + obj.M1);
        System.out.println("Capital of Japan: " + obj.getCapital("Japan"));
        System.out.println("Swapped: " + obj.swapKeyValue());
    }
}