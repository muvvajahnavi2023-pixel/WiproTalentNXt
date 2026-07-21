import java.time.LocalDate;

public class LeapYear {
    public static void main(String[] args) {
        int year = LocalDate.now().getYear();
        boolean isLeap = LocalDate.of(year, 1, 1).isLeapYear();
        System.out.println("Current Year: " + year);
        System.out.println("Is Leap Year: " + isLeap);
    }
}