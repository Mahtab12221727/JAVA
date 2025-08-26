package DATEANDTIME;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TAKEINPUTSTRINGDATE {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the  string");
        String s=sc.nextLine();
        //taking input as like formate
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        //tarnfer value in local value  localdate;
        LocalDate dt=LocalDate.parse(s,dtf);
        DateTimeFormatter f=DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String  s1=dt.format(f);
        System.out.println(s1);
    }
}
