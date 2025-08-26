package STRING1;
import java.util.Scanner;
public class TOGGLE {    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StringBuilder sb=new StringBuilder(sc.nextLine());
        String s="";
        for(int i=0;i<sb.length();i++){
            char c=sb.charAt(i);
            if(c>=65 && c<=90){
                int ascii=(int)c;
                ascii+=32;
                c=(char)ascii;
               s+=c;
            }else if(c>=97 && c<=122){
                int ascii=(int)c;
                ascii-=32;
                c=(char)ascii;
               s+=c;
            }
        }
        System.out.println(s);
    }
}
