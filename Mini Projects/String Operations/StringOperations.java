import java.util.*;

public class StringOperations {

    public static ArrayList<String> performOperations(String s1, String s2) {
        ArrayList<String> result = new ArrayList<>();

        result.add(op1_alternateReplace(s1, s2));
        result.add(op2_replaceLastOccurrence(s1, s2));
        result.add(op3_deleteFirstOccurrence(s1, s2));
        result.add(op4_wrapWithHalves(s1, s2));
        result.add(op5_starOutMatchingChars(s1, s2));

        return result;
    }

    // 1. Character in each alternate index of S1 (0, 2, 4, ...) is replaced with S2
    private static String op1_alternateReplace(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s1.length(); i++) {
            if (i % 2 == 0) {
                sb.append(s2);
            } else {
                sb.append(s1.charAt(i));
            }
        }
        return sb.toString();
    }

    // 2. If S2 appears more than once in S1, replace the LAST occurrence with reverse(S2)
    //    Else return S1 + S2
    private static String op2_replaceLastOccurrence(String s1, String s2) {
        int count = countOccurrences(s1, s2);
        if (count > 1) {
            int lastIdx = s1.lastIndexOf(s2);
            String reversed = new StringBuilder(s2).reverse().toString();
            return s1.substring(0, lastIdx) + reversed + s1.substring(lastIdx + s2.length());
        } else {
            return s1 + s2;
        }
    }

    // 3. If S2 appears more than once in S1, delete the FIRST occurrence of S2
    //    Else return S1
    private static String op3_deleteFirstOccurrence(String s1, String s2) {
        int count = countOccurrences(s1, s2);
        if (count > 1) {
            int firstIdx = s1.indexOf(s2);
            return s1.substring(0, firstIdx) + s1.substring(firstIdx + s2.length());
        } else {
            return s1;
        }
    }

    // 4. Divide S2 into two halves: first half -> beginning of S1, second half -> end of S1
    //    If S2 has odd length n, first half gets (n/2)+1 letters, remainder goes to second half
    private static String op4_wrapWithHalves(String s1, String s2) {
        int n = s2.length();
        int firstHalfLen = (n % 2 == 0) ? (n / 2) : (n / 2) + 1;
        String firstHalf = s2.substring(0, firstHalfLen);
        String secondHalf = s2.substring(firstHalfLen);
        return firstHalf + s1 + secondHalf;
    }

    // 5. Any character in S1 that also appears in S2 is replaced with '*'
    private static String op5_starOutMatchingChars(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        for (char c : s1.toCharArray()) {
            if (s2.indexOf(c) != -1) {
                sb.append('*');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Counts non-overlapping-search occurrences (advances by 1 each time so
    // overlapping matches like "AAA" containing "AA" twice are still counted)
    private static int countOccurrences(String s1, String s2) {
        int count = 0;
        int idx = 0;
        while ((idx = s1.indexOf(s2, idx)) != -1) {
            count++;
            idx++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter S1");
        String s1 = sc.nextLine().trim();

        System.out.println("Enter S2");
        String s2 = sc.nextLine().trim();

        ArrayList<String> output = performOperations(s1, s2);

        System.out.println("Output: " + output);

        sc.close();
    }
}
