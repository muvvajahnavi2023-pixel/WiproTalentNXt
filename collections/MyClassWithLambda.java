// Functional Interface
interface WordCount{
    int count(String str);
}

public class MyClassWithLambda {
    public static void main(String[] args) {
        // Lambda to count words in a string
        WordCount wc = (str) -> {
            if(str == null || str.trim().isEmpty())
                return 0;
            String[] words = str.trim().split("\\s+"); // split by space
            return words.length;
        };
        
        String s1 = "Hello World from Lambda";
        String s2 = "Java is awesome";
        
        System.out.println("String: \"" + s1 + "\"");
        System.out.println("Word Count: " + wc.count(s1));
        
        System.out.println("\nString: \"" + s2 + "\"");
        System.out.println("Word Count: " + wc.count(s2));
    }
}