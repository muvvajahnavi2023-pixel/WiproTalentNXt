import java.time.LocalDate;

public class TodayDate {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate after10Days = today.plusDays(10);
        System.out.println("Today's Date: " + today);
        System.out.println("Date after 10 days: " + after10Days);
    }
}