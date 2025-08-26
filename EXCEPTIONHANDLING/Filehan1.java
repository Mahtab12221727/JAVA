package EXCEPTIONHANDLING;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
public class Filehan1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="show.txtx/example.txt";
        int n=0;
        try (BufferedReader reader=new BufferedReader(new FileReader(s))){
            String l;
            while((l=reader.readLine())!=null){
                n++;
                System.out.println(l);
                System.out.println(l.length());
            }
         } catch (IOException e) {
  System.out.println("file erro");
        }
        System.out.println(n);
    }    
}
