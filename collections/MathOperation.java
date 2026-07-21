// Functional Interface
interface FactorialInterface{
    int factorial(int n);
}

class MathOperation{
    // Instance method
    public int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = fact * i;
        }
        return fact;
    }
}

public class FactorialMethodRef {
    public static void main(String[] args) {
        MathOperation obj = new MathOperation();
        
        // Method Reference to instance method: obj::factorial
        FactorialInterface fi = obj::factorial;
        
        int num = 5;
        System.out.println("Factorial of " + num + " = " + fi.factorial(num));
    }
}