package STRING1;

public class INSERTANDDELETE {
    public static void main(String[] args) {
        
        StringBuilder sb=new StringBuilder("abcde");
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
        sb.append("sxy");
        System.out.println(sb);
        sb.delete(1,3);
        System.out.println(sb);
        sb.insert(1,2);
        sb.insert(1,"hi");
        System.out.println(sb);
    }
}
