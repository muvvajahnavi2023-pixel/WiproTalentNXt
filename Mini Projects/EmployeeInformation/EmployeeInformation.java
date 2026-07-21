import java.util.Scanner;

public class Project1 {

    public static void main(String[] args) {

        // Employee data arrays (parallel arrays, as required)
        int[] empNo        = {1001, 1002, 1003, 1004, 1005, 1006, 1007};
        String[] empName   = {"Ashish", "Sushma", "Rahul", "Chahat", "Ranjan", "Suman", "Tanmay"};
        String[] joinDate  = {"01/04/2009", "23/08/2012", "12/11/2008", "29/01/2013", "16/07/2005", "1/1/2000", "12/06/2006"};
        char[] desigCode   = {'e', 'c', 'k', 'r', 'm', 'e', 'c'};
        String[] department= {"R&D", "PM", "Acct", "Front Desk", "Engg", "Manufacturing", "PM"};
        int[] basic        = {20000, 30000, 10000, 12000, 50000, 23000, 29000};
        int[] hra          = {8000, 12000, 8000, 6000, 20000, 9000, 12000};
        int[] it           = {3000, 9000, 1000, 2000, 20000, 4400, 10000};

        // Check that an employee id was passed on the command line
        if (args.length == 0) {
            System.out.println("Please provide an employee id as a command line argument.");
            return;
        }

        int searchId;
        try {
            searchId = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid employee id : " + args[0]);
            return;
        }

        // Search for the employee
        int index = -1;
        for (int i = 0; i < empNo.length; i++) {
            if (empNo[i] == searchId) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("There is no employee with empid : " + searchId);
            return;
        }

        // Determine Designation and DA using switch-case
        String designation;
        int da;

        switch (desigCode[index]) {
            case 'e':
                designation = "Engineer";
                da = 20000;
                break;
            case 'c':
                designation = "Consultant";
                da = 32000;
                break;
            case 'k':
                designation = "Clerk";
                da = 12000;
                break;
            case 'r':
                designation = "Receptionist";
                da = 15000;
                break;
            case 'm':
                designation = "Manager";
                da = 40000;
                break;
            default:
                designation = "Unknown";
                da = 0;
                break;
        }

        // Salary = Basic + HRA + DA - IT
        int salary = basic[index] + hra[index] + da - it[index];

        // Print the output in the expected format
        System.out.printf("%-10s%-15s%-15s%-15s%-10s%n",
                "Emp No.", "Emp Name", "Department", "Designation", "Salary");
        System.out.printf("%-10d%-15s%-15s%-15s%-10d%n",
                empNo[index], empName[index], department[index], designation, salary);
    }
}
