public class CaseConvert {
    public static void main(String[] args) {
        char ch = 'a'; // you can change this: 'A', 'z', 'M'
        
        if(ch >= 'a' && ch <= 'z') {
            char upper = (char)(ch - 32); // lowercase to uppercase
            System.out.println(ch + "->" + upper);
        }
        else if(ch >= 'A' && ch <= 'Z') {
            char lower = (char)(ch + 32); // uppercase to lowercase
            System.out.println(ch + "->" + lower);
        }
        else {
            System.out.println("Not an alphabet");
        }
    }
}