package ARRAY;
import java.util.ArrayList;
public class ARRAYLLIST {
    public static void main(String s[]){
    ArrayList<Integer>arr=new ArrayList<>(6);
    arr.add(0,1);// initilization value  add function
    arr.add(1,2);
    arr.add(2,3);
    arr.add(3,4);
    arr.add(4,5);
    arr.add(5,6);
arr.add(90);
System.out.println(arr.size()+" ");
    //System.out.println("hello");
   // int []arr1={1,2,3};
   //modify value using set function
   arr.set(2,18);
    System.out.println(arr);
    for(int i=0;i<arr.size();i++){// get functin use for display
        System.out.print(arr.get(i)+" ");
    }

}
}
