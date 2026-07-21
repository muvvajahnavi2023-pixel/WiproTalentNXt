import java.util.ArrayList;

public class MonthsList{
    public static void main(String[] args) {
        // Create ArrayList
        ArrayList<String> months = new ArrayList<>();
        
        // Add all months
        months.add("January");
        months.add("February");
        months.add("March");
        months.add("April");
        months.add("May");
        months.add("June");
        months.add("July");
        months.add("August");
        months.add("September");
        months.add("October");
        months.add("November");
        months.add("December");
        
        // Print
        System.out.println("Months of the Year:");
        System.out.println(months);
        
        // Print one by one
        System.out.println("\nPrinting one by one:");
        for(String m : months){
            System.out.println(m);
        }
    }
}