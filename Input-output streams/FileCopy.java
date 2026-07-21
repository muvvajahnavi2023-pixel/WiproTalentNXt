import java.io.*;
import java.util.*;

public class FileCopy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input file name");
        String inFile = sc.nextLine();
        System.out.println("Enter the output file name");
        String outFile = sc.nextLine();
        
        try {
            FileReader fr = new FileReader(inFile);
            FileWriter fw = new FileWriter(outFile);
            int i;
            while((i = fr.read()) != -1){
                fw.write(i);
            }
            fr.close();
            fw.close();
            System.out.println("File is copied.");
        } catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}