import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    int empNo;
    String name;
    int age;
    String location;
    
    public Employee(int empNo, String name, int age, String location) {
        this.empNo = empNo;
        this.name = name;
        this.age = age;
        this.location = location;
    }
    
    public String toString() {
        return empNo + " + name + " + age + " + location;
    }
}

public class EmployeeFilter {
    public static void main(String[] args) {
        ArrayList<Employee> al = new ArrayList<>();
        al.add(new Employee(101, "Ravi", 25, "Pune"));
        al.add(new Employee(102, "Sita", 30, "Mumbai"));
        al.add(new Employee(103, "Kiran", 28, "Pune"));
        al.add(new Employee(104, "Anu", 22, "Delhi"));
        al.add(new Employee(105, "Rahul", 27, "Pune"));
        
        List<Employee> result = al.stream()
            .filter(e -> e.location.equals("Pune"))
            .collect(Collectors.toList());
            
        result.forEach(System.out::println);
    }
}