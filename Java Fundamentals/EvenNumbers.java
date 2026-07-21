public class EvenNumbers {
    public static void main(String[] args) {
        for(int i = 24; i <= 57; i++) { // 23 is odd, so start from 24
            if(i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}