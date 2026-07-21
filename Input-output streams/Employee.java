import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

// 1. Implement Serializable for serialization
public class Employee implements Serializable {
    // Optional but good practice
    private static final long serialVersionUID = 1L;
    
    // Properties
    private String name;
    private Date dateOfBirth;
    private String department;
    private String designation;
    private double salary;
    
    // 2. No-argument constructor
    public Employee(){}
    
    // 3. Parameterized constructor
    public Employee(String name, Date dateOfBirth, String department, String designation, double salary){
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }
    
    // 4. Getters and Setters
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    
    public Date getDateOfBirth(){ return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth){ this.dateOfBirth = dateOfBirth; }
    
    public String getDepartment(){ return department; }
    public void setDepartment(String department){ this.department = department; }
    
    public String getDesignation(){ return designation; }
    public void setDesignation(String designation){ this.designation = designation; }
    
    public double getSalary(){ return salary; }
    public void setSalary(double salary){ this.salary = salary; }
    
    // To print nicely
    public String toString(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return "Employee[name=" + name + 
               ", DOB=" + sdf.format(dateOfBirth) + 
               ", Dept=" + department + 
               ", Designation=" + designation + 
               ", Salary=" + salary + "]";
    }
    
    public static void main(String[] args) {
        try {
            // Step 1: Create Employee object
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Date dob = sdf.parse("15-08-1995");
            Employee emp = new Employee("Arjun", dob, "IT", "Software Engineer", 850000.0);
            
            System.out.println("Original Object:");
            System.out.println(emp);
            
            // Step 2: SERIALIZATION - Save object to "data" file
            FileOutputStream fos = new FileOutputStream("data");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(emp);
            oos.close();
            fos.close();
            System.out.println("\nObject Serialized and saved to 'data' file");
            
            // Step 3: DESERIALIZATION - Read object from "data" file
            FileInputStream fis = new FileInputStream("data");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Employee emp2 = (Employee) ois.readObject(); // typecast needed
            ois.close();
            fis.close();
            
            System.out.println("\nObject Deserialized:");
            System.out.println(emp2);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}