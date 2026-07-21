import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;

public class CountryCapitalMap {
    HashMap<String, String> M1; // instance variable: Key=Country, Value=Capital
    
    public CountryCapitalMap(){
        M1 = new HashMap<>();
    }
    
    // 1. saveCountryCapital
    public HashMap<String, String> saveCountryCapital(String countryName, String capital){
        M1.put(countryName, capital);
        return M1;
    }
    
    // 2. getCapital by Country
    public String getCapital(String countryName){
        return M1.get(countryName); // returns null if not found
    }
    
    // 3. getCountry by Capital
    public String getCountry(String capitalName){
        for(Map.Entry<String, String> entry : M1.entrySet()){
            if(entry.getValue().equals(capitalName)){
                return entry.getKey();
            }
        }
        return null;
    }
    
    // 4. Swap key-value: Capital as Key, Country as Value
    public HashMap<String, String> swapKeyValue(){
        HashMap<String, String> M2 = new HashMap<>();
        for(Map.Entry<String, String> entry : M1.entrySet()){
            M2.put(entry.getValue(), entry.getKey());
        }
        return M2;
    }
    
    // 5. Get all Countries as ArrayList
    public ArrayList<String> getAllCountries(){
        ArrayList<String> list = new ArrayList<>();
        for(String country : M1.keySet()){
            list.add(country);
        }
        return list;
    }
    
    public static void main(String[] args) {
        CountryCapitalMap obj = new CountryCapitalMap();
        
        obj.saveCountryCapital("India", "Delhi");
        obj.saveCountryCapital("Japan", "Tokyo");
        obj.saveCountryCapital("USA", "Washington");
        
        System.out.println("M1 Map: " + obj.M1);
        
        System.out.println("\nCapital of Japan: " + obj.getCapital("Japan"));
        System.out.println("Country with capital Delhi: " + obj.getCountry("Delhi"));
        
        System.out.println("\nM2 Map Swapped: " + obj.swapKeyValue());
        System.out.println("All Countries: " + obj.getAllCountries());
    }
}