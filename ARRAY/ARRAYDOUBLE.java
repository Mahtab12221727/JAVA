package ARRAY;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class ARRAYDOUBLE {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Double>d=new ArrayList<>();
        System.out.println("Enter thevalue of arraylist");
        for(int i=0;i<6;i++){
            double d1=sc.nextDouble();
            d.add(d1);
        }
        System.out.println(d);
        Collections.sort(d);
        System.out.println(d);
    }
}
