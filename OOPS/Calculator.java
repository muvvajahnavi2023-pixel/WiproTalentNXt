public class Calculator {
    
    // 1. static method for int power
    public static int powerInt(int num1, int num2){
        return (int)Math.pow(num1, num2);
    }
    
    // 2. static method for double power
    public static double powerDouble(double num1, int num2){
        return Math.pow(num1, num2);
    }
    
    public static void main(String[] args) {
        // 3. Test both methods
        int result1 = powerInt(2, 5);
        System.out.println("2^5 = " + result1);
        
        int result2 = powerInt(10, 3);
        System.out.println("10^3 = " + result2);
        
        double result3 = powerDouble(2.5, 3);
        System.out.println("2.5^3 = " + result3);
        
        double result4 = powerDouble(5.0, 2);
        System.out.println("5.0^2 = " + result4);
    }
}