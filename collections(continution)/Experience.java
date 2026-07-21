import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Experience {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Joining Date yyyy-mm-dd: ");
        String input = sc.nextLine();
        LocalDate joiningDate = LocalDate.parse(input);
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(joiningDate, currentDate);
        System.out.println("Experience: " + period.getYears() + " Years " + period.getMonths() + " Months " + period.getDays() + " Days");
    }
}