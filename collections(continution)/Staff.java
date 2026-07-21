import java.util.*;
import java.util.function.Function;

class Staff {
    int id; String name; String location; double salary;
    Staff(int id, String name, String location, double salary) {
        this.id = id; this.name = name; this.location = location; this.salary = salary;
    }
    public String getLocation() { return location; }
}

public class LocationExtractor {
    public static ArrayList<String> getLocations(ArrayList<Staff> list, Function<Staff, String> func) {
        ArrayList<String> locations = new ArrayList<>();
        for(Staff s : list) locations.add(func.apply(s));
        return locations;
    }
    
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Staff(1, "Akhil", "Hyderabad", 50000));
        staffList.add(new Staff(2, "Bhavya", "Bangalore", 60000));
        staffList.add(new Staff(3, "Chandu", "Chennai", 45000));
        staffList.add(new Staff(4, "Divya", "Pune", 55000));
        staffList.add(new Staff(5, "Eshwar", "Vizag", 70000));
        
        ArrayList<String> locs = getLocations(staffList, Staff::getLocation);
        System.out.println(locs);
    }
}