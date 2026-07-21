public class Interest {
    public static void main(String[] args) {
        if(args.length < 2) {
            System.out.println("Please enter Gender and Age");
            return;
        }
        
        String gender = args[0];
        int age = Integer.parseInt(args[1]);
        double interest = 0.0;
        
        if(gender.equals("Female")) {
            if(age >= 1 && age <= 58)
                interest = 8.2;
            else if(age >= 59 && age <= 100)
                interest = 9.2;
        } 
        else if(gender.equals("Male")) {
            if(age >= 1 && age <= 58)
                interest = 8.4;
            else if(age >= 59 && age <= 100)
                interest = 10.5;
        }
        
        if(interest > 0)
            System.out.println("Percentage of interest: " + interest + "%");
        else
            System.out.println("Invalid Age or Gender");
    }
}