package ARRAY.STRING;
import java.util.*;
public class REVISION {
    //for array
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int []a=new int[3];
        for(int i=0;i<3;i++){
            a[i]=sc.nextInt();
        }
        //siort array;
        Arrays.sort(a);
        for(int i=0;i<3;i++){
            System.out.print(a[i]+" ");
        }
       // arraylist 
        ArrayList<Integer>a=new ArrayList<>();
        for(int i=5;i>0;i--){
            a.add(i);
        }
        System.out.println(a.size());
        for(int i=0;i<a.size();i++){
            System.out.print(a.get(i)+" ");
        }
        //sort arraylist using collection
        Collections.sort(a);
        System.out.println();
        for(int i=0;i<a.size();i++){
            System.out.print(a.get(i)+" ");
        }
        String s=sc.nextLine();
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        for(int i=0;i<s.length();i++){
            System.out.print(s.charAt(i)+" ");
        }
        //StringBuilder
        StringBuilder sb=new StringBuilder();
        String s="system";
        char []c=s.toCharArray();
        Arrays.sort(c);
         LocalDate ld=LocalDate.now();
        System.out.println(ld);
        //Loccal time
        LocalTime lt=LocalTime .now();
        System.out.println(lt);
        //dateforma
        //LocalDate ld1=LocalDate.parse(s,ldt);
       // System.out.println(ld1);
        long l=ld1.ChronoUnit.DAYS.between(ld,ld1);
        System.out.println(l);
           LocalDate ld1=ld.minus(1,ChronoUnit.DAYS);
       LocalTime lt2=LocalTime.minus(1,ChronoUnit.HOURS);
        // //    System.out.println(ld1);
        
        String s=sc.nextLine();
        String s1=sc.nextLine();
        DateTimeFormatter ldt=DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate ld1=LocalDate.parse(s,ldt);
        LocalDate ld2=LocalDate.parse(s1,ldt);
        long l=ChronoUnit.DAYS.between(ld1,ld2);
        System.out.println(l);
        //format change
        DateTimeFormatter ldt1=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate ld3=ld1.minus(1,ChronoUnit.DAYS);
        System.out.println(ld3);
        //now chage value  to string
        String s2=ld1.format(ldt1);
        String s3=ld2.format(ldt1);
        System.out.println(s2);
        System.out.println(s3);



        


       // StringBuilder sb=new StringBuilder(s);
        

    }
}




