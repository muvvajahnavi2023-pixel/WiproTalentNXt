import java.util.Scanner;

public class AverageMarks {

    static void validateMarks(int marks) throws NegativeMarksException, OutOfRangeMarksException {
        if (marks < 0) {
            throw new NegativeMarksException("Marks cannot be negative: " + marks);
        }
        if (marks > 100) {
            throw new OutOfRangeMarksException("Marks cannot be greater than 100: " + marks);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter name of student 1:");
            String name1 = sc.nextLine();
            int[] marks1 = new int[3];
            System.out.println("Enter marks in 3 subjects for " + name1 + ":");
            for (int i = 0; i < 3; i++) {
                marks1[i] = Integer.parseInt(sc.nextLine().trim());
                validateMarks(marks1[i]);
            }

            System.out.println("Enter name of student 2:");
            String name2 = sc.nextLine();
            int[] marks2 = new int[3];
            System.out.println("Enter marks in 3 subjects for " + name2 + ":");
            for (int i = 0; i < 3; i++) {
                marks2[i] = Integer.parseInt(sc.nextLine().trim());
                validateMarks(marks2[i]);
            }

            double avg1 = (marks1[0] + marks1[1] + marks1[2]) / 3.0;
            double avg2 = (marks2[0] + marks2[1] + marks2[2]) / 3.0;

            System.out.println("Average marks of " + name1 + " = " + avg1);
            System.out.println("Average marks of " + name2 + " = " + avg2);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integer values for marks.");
        } catch (NegativeMarksException | OutOfRangeMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
