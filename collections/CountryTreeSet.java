import java.util.TreeSet;

public class CountryTreeSet {
    TreeSet<String> H1;
    
    public CountryTreeSet(){
        H1 = new TreeSet<>(); // Auto sorted
    }
    
    public TreeSet<String> saveCountryNames(String countryName){
        H1.add(countryName);
        return H1;
    }
    
    public String getCountry(String countryName){
        if(H1.contains(countryName)){
            return countryName;
        }
        return null;
    }
    
    public static void main(String[] args) {
        CountryTreeSet obj = new CountryTreeSet();
        
        obj.saveCountryNames("India");
        obj.saveCountryNames("USA");
        obj.saveCountryNames("UK");
        
        System.out.println("TreeSet Sorted: " + obj.H1);
        System.out.println("Search UK: " + obj.getCountry("UK"));
    }
}