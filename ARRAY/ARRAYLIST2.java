package ARRAY;
import java.util.ArrayList;
import java.util.Collections;
public class ARRAYLIST2 {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
a.add(1);
a.add(2);
a.add(3);
a.add(4);
a.add(5);
System.out.println(a);
a.remove(1);// this func use for remove elememnt from back
System.out.println(a);
//sirt the arraylist 
Collections.sort(a);
System.out.println(a);

    }
}
