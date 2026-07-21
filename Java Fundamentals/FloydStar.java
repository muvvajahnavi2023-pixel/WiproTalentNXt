public class FloydStar {
    public static void main(String[] args) {
        int rows = 3; // you can change number of rows
        
        // Using for loop
        for(int i = 1; i <= rows; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}