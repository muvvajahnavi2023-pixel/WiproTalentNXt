public class TestEmployee {
    public static void main(String[] args) {
        // Create Employee object
        Employee e1 = new Employee("Ravi Kumar", 750000.0, 2020, "NIN123456");
        
        System.out.println("Employee Details:");
        System.out.println(e1);
        
        System.out.println("\nUsing Getters:");
        System.out.println("Name: " + e1.getName());
        System.out.println("Annual Salary: " + e1.getAnnualSalary());
        System.out.println("Year Started: " + e1.getYearStarted());
        System.out.println("NIN: " + e1.getNationalInsuranceNumber());
        
        // Test Setters
        e1.setAnnualSalary(850000.0);
        e1.setName("Ravi K");
        System.out.println("\nAfter Update:");
        System.out.println(e1);
    }
}