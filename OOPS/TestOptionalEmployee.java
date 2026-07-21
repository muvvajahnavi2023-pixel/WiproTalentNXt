import java.util.Optional;

public class TestOptionalEmployee {
    public static void main(String[] args) {
        Employee employee = null; // may be initialized to null

        Optional<Employee> optionalEmployee = Optional.ofNullable(employee);

        try {
            Employee result = optionalEmployee.orElseThrow(
                    () -> new InvalidEmployeeException("Employee object is null / invalid"));
            System.out.println("Employee: " + result.getName());
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
