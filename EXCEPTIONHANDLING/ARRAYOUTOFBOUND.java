package EXCEPTIONHANDLING;

public class ARRAYOUTOFBOUND {
public static void main(String[] args) {
    int []a=new int[3];
    //System.out.println(a[4]);
    System.out.println("hello");
    try {
        int n=5/0;
        System.out.println(a[4]);
    // } catch (IndexOutOfBoundsException e) {
    //     System.out.println("you try access ele out bound");
    // }catch(ArithmeticException e){
    //     System.out.println(e.getMessage());
    //     System.out.println("/0");
    }catch(Exception e){
        System.out.println(e.getMessage());
    }finally{
        System.out.println("always print");
    }
    System.out.println("By guyes");
}

}
