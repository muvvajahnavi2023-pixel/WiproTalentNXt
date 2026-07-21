public class PalUsingCmd {
    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("Please enter a number");
            return;
        }
        
        String original = args[0];
        int num = Integer.parseInt(original);
        int temp = num;
        int reverse = 0;
        
        while(temp!= 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }
        
        if(num == reverse)
            System.out.println(original + " is a palindrome");
        else
            System.out.println(original + " is not a palindrome");
    }
}