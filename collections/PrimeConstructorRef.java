interface PrimeInterface{
    void create(int n);
}

class PrimeChecker{
    public PrimeChecker(int n){
        boolean isPrime = true;
        if(n <= 1) isPrime = false;
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                isPrime = false;
                break;
            }
        }
        if(isPrime)
            System.out.println(n + " is Prime");
        else
            System.out.println(n + " is Not Prime");
    }
}

public class PrimeConstructorRef {
    public static void main(String[] args) {
        PrimeInterface pi = PrimeChecker::new;
        pi.create(17);
        pi.create(20);
    }
}