public class Employee {
    int empId;
    String empName;
    String email;
    String gender;
    float salary;
    
    public Employee(int empId, String empName, String email, String gender, float salary){
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.gender = gender;
        this.salary = salary;
    }
    
    public void GetEmployeeDetails(){
        System.out.println("ID: " + empId + ", Name: " + empName + 
                           ", Email: " + email + ", Gender: " + gender + ", Salary: " + salary);
    }
}