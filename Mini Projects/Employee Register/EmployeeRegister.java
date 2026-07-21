import java.util.*;

class Employee implements Comparable<Employee> {
    private String firstName;
    private String lastName;
    private String mobile;
    private String email;
    private String address;

    public Employee(String firstName, String lastName, String mobile, String email, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }

    // Sort by first name
    @Override
    public int compareTo(Employee other) {
        return this.firstName.compareTo(other.firstName);
    }
}

public class EmployeeRegister {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of Employees");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Generic collection - sorted automatically by Employee's compareTo (first name)
        List<Employee> employeeList = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter Employee " + i + " Details:");

            System.out.println("Enter the Firstname");
            String firstName = sc.nextLine().trim();

            System.out.println("Enter the Lastname");
            String lastName = sc.nextLine().trim();

            System.out.println("Enter the Mobile");
            String mobile = sc.nextLine().trim();

            System.out.println("Enter the Email");
            String email = sc.nextLine().trim();

            System.out.println("Enter the Address");
            String address = sc.nextLine().trim();

            employeeList.add(new Employee(firstName, lastName, mobile, email, address));
        }

        // Sort using Generics (Collections.sort relies on Comparable<Employee>)
        Collections.sort(employeeList);

        System.out.println();
        System.out.println("Employee List:");
        System.out.println();
        System.out.format("%-15s %-15s %-15s %-30s %-15s\n",
                "FirstName", "SecondName", "MobileNumber", "Email", "Address");

        for (Employee e : employeeList) {
            System.out.format("%-15s %-15s %-15s %-30s %-15s\n",
                    e.getFirstName(), e.getLastName(), e.getMobile(), e.getEmail(), e.getAddress());
        }

        sc.close();
    }
}
