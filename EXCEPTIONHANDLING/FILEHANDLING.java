package EXCEPTIONHANDLING;
import java.io.*;
import java.util.*;
public class FILEHANDLING {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="example.txt";
        try (BufferedReader reader=new BufferedReader(new FileReader(s))){
            String l;
            while((l=reader.readLine())!=null){
                System.out.println(l);
            }
         } catch (IOException e) {
  System.out.println("file erro");
        }
    }
}

