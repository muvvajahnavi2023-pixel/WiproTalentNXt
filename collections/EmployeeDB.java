import java.util.ArrayList;
import java.util.Iterator;

public class EmployeeDB {
    ArrayList<Employee> list;
    
    public EmployeeDB(){
        list = new ArrayList<>();
    }
    
    // ii) Add employee
    public boolean addEmployee(Employee e){
        return list.add(e);
    }
    
    // iii) Delete employee by empId
    public boolean deleteEmployee(int empId){
        Iterator<Employee> itr = list.iterator();
        while(itr.hasNext()){
            Employee e = itr.next();
            if(e.empId == empId){
                list.remove(e);
                return true;
            }
        }
        return false;
    }
    
    // iv) Show PaySlip
    public String showPaySlip(int empId){
        for(Employee e : list){
            if(e.empId == empId){
                return "---- PaySlip ----\n" +
                       "Employee ID: " + e.empId + "\n" +
                       "Name: " + e.empName + "\n" +
                       "Salary: " + e.salary + "\n" +
                       "----------------";
            }
        }
        return "Employee not found";
    }
    
    public static void main(String[] args) {
        EmployeeDB db = new EmployeeDB();
        
        // Add employees
        db.addEmployee(new Employee(101, "Ravi", "ravi@mail.com", "Male", 50000f));
        db.addEmployee(new Employee(102, "Sita", "sita@mail.com", "Female", 60000f));
        db.addEmployee(new Employee(103, "Kiran", "kiran@mail.com", "Male", 55000f));
        
        System.out.println("All Employees:");
        for(Employee e : db.list){
            e.GetEmployeeDetails();
        }
        
        System.out.println("\n" + db.showPaySlip(102));
        
        db.deleteEmployee(101);
        System.out.println("\nAfter deleting 101:");
        for(Employee e : db.list){
            e.GetEmployeeDetails();
        }
    }
}