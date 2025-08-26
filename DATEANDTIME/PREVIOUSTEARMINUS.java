package DATEANDTIME;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
public class PREVIOUSTEARMINUS {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in); 
      System.out.println("enter the string");
      String s=sc.nextLine();
      System.out.println("enter the 2nd value");
      String s1=sc.nextLine();
      DateTimeFormatter ldt=DateTimeFormatter.ofPattern("yyyy/MM/dd");
      LocalDate ld=LocalDate.parse(s,ldt); 
      LocalDate ld1=LocalDate.parse(s1,ldt);
      //for pattern change creaste extra datetime formatter
      DateTimeFormatter ldt1=DateTimeFormatter.ofPattern("dd-MM-yyyy");
      //convert date to pattern use format
      String s2=ld.format(ldt1);
      System.out.println(s2);
      long l=ChronoUnit.DAYS.between(ld,ld1);
      System.out.println(l);
    }
}
