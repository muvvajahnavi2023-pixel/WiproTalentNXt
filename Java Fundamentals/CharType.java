public class CharType {
    public static void main(String[] args) {
        char ch = '7'; // you can change this: 'A', '5', '@'
        
        if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
            System.out.println("Alphabet");
        else if(ch >= '0' && ch <= '9')
            System.out.println("Digit");
        else
            System.out.println("Special Character");
    }
}