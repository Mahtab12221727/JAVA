package STRING1;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.*;
import java.util.Arrays;
import java.uti.time.*;
import java.util.Scanner;
public class STRINGSORTING {
    public static void main(String[] args) {
        // String s="system";
        // //convert string into character array;
        // char []ch=s.toCharArray();
        // char []c={'q','a','t'};
        // Arrays.sort(ch);
        // for(int i=0;i<ch.length;i++){
        //     System.out.print(ch[i]+" ");
        // }
        // StringBuilder sb=new StringBuilder("bagg");
        // String s1=sb.toString();
        // char []c1=s1.toCharArray();
        // Arrays.sort(c1); 
        // System.out.println();
        // for(int i=0;i<c1.length;i++){
        //     System.out.print(c1[i]+" ");
        // }
        //date and time formate
        LocalDate ld=LocalDate.now();
        System.out.println(ld);
        //Loccal time
        LocalTime lt=LocalTime .now();
        System.out.println(lt);
        //dateforma
        String s=Scanner.nextLine();
        DateTimeFormatter ldt=DateTimeFormatter();
    }
}
