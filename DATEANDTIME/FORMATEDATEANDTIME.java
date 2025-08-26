package DATEANDTIME;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class FORMATEDATEANDTIME {
    public static void main(String[] args) {
        LocalDate ld=LocalDate.now();
        System.out.println(ld);
        //formate of date print
        String s=ld.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(s);
    }
}
