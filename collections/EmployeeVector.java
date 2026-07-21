import java.util.Vector;
import java.util.Iterator;
import java.util.Enumeration;

class Employee {
    int empId;
    String empName;
    
    public Employee(int empId, String empName){
        this.empId = empId;
        this.empName = empName;
    }
    
    public String toString(){
        return "Employee[ID=" + empId + ", Name=" + empName + "]";
    }
}

public class EmployeeVector {
    public static void main(String[] args) {
        Vector<Employee> vec = new Vector<>();
        
        vec.add(new Employee(101, "Ravi"));
        vec.add(new Employee(102, "Sita"));
        vec.add(new Employee(103, "Kiran"));
        
        // 1. Using Iterator
        System.out.println("Using Iterator:");
        Iterator<Employee> itr = vec.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        
        // 2. Using Enumeration - Vector specific
        System.out.println("\nUsing Enumeration:");
        Enumeration<Employee> en = vec.elements();
        while(en.hasMoreElements()){
            System.out.println(en.nextElement());
        }
    }
}