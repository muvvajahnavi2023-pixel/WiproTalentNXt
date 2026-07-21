import java.util.*;
import java.util.function.Predicate;

public class PalindromeFilter {
    public static ArrayList<String> getPalindromes(ArrayList<String> list, Predicate<String> p) {
        ArrayList<String> result = new ArrayList<>();
        for(String word : list) if(p.test(word)) result.add(word);
        return result;
    }
    
    public static void main(String[] args) {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("mom","python","wow","apple","civic","book","tenet","laptop","anna","car"));
        ArrayList<String> palindromeWords = getPalindromes(wordList, s -> s.equals(new StringBuilder(s).reverse().toString()));
        System.out.println(palindromeWords);
    }
}