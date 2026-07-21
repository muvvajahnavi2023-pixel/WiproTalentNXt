import java.io.*;
import java.util.*;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input file name");
        String inFile = sc.nextLine();
        System.out.println("Enter the output file name");
        String outFile = sc.nextLine();
        
        HashMap<String, Integer> map = new HashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(inFile));
            String line;
            while((line = br.readLine()) != null){
                String[] words = line.toLowerCase().split("\\W+");
                for(String word : words){
                    if(!word.isEmpty())
                        map.put(word, map.getOrDefault(word, 0) + 1);
                }
            }
            br.close();
            
            BufferedWriter bw = new BufferedWriter(new FileWriter(outFile));
            for(Map.Entry<String, Integer> entry : map.entrySet()){
                bw.write(entry.getKey() + " : " + entry.getValue());
                bw.newLine();
            }
            bw.close();
            System.out.println("Word count written to " + outFile);
        } catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}