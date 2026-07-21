import java.io.*;
import java.util.*;

/**
 * Employee Management System
 * A simple menu-based console application that lets the user
 * add employee records and display all stored employee records.
 * Data is persisted to a text file (employees.txt) so records
 * survive between runs of the program.
 */
public class EmployeeManagementSystem {

    // Name of the file used to store employee records
    private static final String FILE_NAME = "employees.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Main Menu");
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All");
            System.out.println("3. Exit");

            choice = readInt(scanner);

            switch (choice) {
                case 1:
                    addEmployee(scanner);
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }

        } while (choice != 3);

        scanner.close();
    }

    /**
     * Reads an integer safely from the scanner, re-prompting on
     * invalid (non-numeric) input.
     */
    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return value;
    }

    /**
     * Gathers employee details from the user and appends them
     * to the employees file.
     */
    private static void addEmployee(Scanner scanner) {
        System.out.print("Enter Employee ID: ");
        int id = readInt(scanner);

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Employee Age: ");
        int age = readInt(scanner);

        System.out.print("Enter Employee Salary: ");
        double salary = readDouble(scanner);

        // Append the record to the file, one employee per line,
        // fields separated by a comma.
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(id + "," + name + "," + age + "," + salary);

        } catch (IOException e) {
            System.out.println("Error saving employee record: " + e.getMessage());
        }
    }

    /**
     * Reads a double safely from the scanner, re-prompting on
     * invalid input.
     */
    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume leftover newline
        return value;
    }

    /**
     * Reads all employee records from the file and prints them
     * in a simple report format.
     */
    private static void displayAll() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("----Report-----");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean anyRecords = false;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", 4);
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    String age = parts[2];
                    String salary = parts[3];
                    System.out.println(id + " " + name + " " + age + " " + salary);
                    anyRecords = true;
                }
            }

            if (!anyRecords) {
                System.out.println("No employee records found.");
            }

        } catch (IOException e) {
            System.out.println("Error reading employee records: " + e.getMessage());
        }

        System.out.println("----End of Report-----");
    }
}
