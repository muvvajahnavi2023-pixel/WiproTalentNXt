public class Employee extends Person {  // Inheritance
    private double annualSalary;
    private int yearStarted;
    private String nationalInsuranceNumber;
    
    public Employee(String name, double annualSalary, int yearStarted, String nationalInsuranceNumber){
        super(name);  // Call parent constructor
        this.annualSalary = annualSalary;
        this.yearStarted = yearStarted;
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }
    
    // Getters and Setters
    public double getAnnualSalary(){
        return annualSalary;
    }
    
    public void setAnnualSalary(double annualSalary){
        this.annualSalary = annualSalary;
    }
    
    public int getYearStarted(){
        return yearStarted;
    }
    
    public void setYearStarted(int yearStarted){
        this.yearStarted = yearStarted;
    }
    
    public String getNationalInsuranceNumber(){
        return nationalInsuranceNumber;
    }
    
    public void setNationalInsuranceNumber(String nationalInsuranceNumber){
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }
    
    public String toString(){
        return "Employee[Name=" + getName() + ", Salary=" + annualSalary + 
               ", Year=" + yearStarted + ", NIN=" + nationalInsuranceNumber + "]";
    }
}