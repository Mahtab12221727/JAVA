package DATEANDTIME;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
public class LOCALTIME {
    public static void main(String[] args) {
        LocalTime lt=LocalTime.parse("06:30");
        System.out.println(lt);
        //add hour value 1
        LocalTime lt1=lt.plus(1,ChronoUnit.HOURS);
        System.out.println(lt1);
        //add minut
        LocalTime lt2=lt.plus(21,ChronoUnit.MINUTES);
    System.out.println(lt2);
    //minus function
    LocalTime lt3=lt.minus(4,ChronoUnit.HOURS);
    System.out.println(lt3);
    //Minus of minutes
    LocalTime lt4=lt.minus(40,ChronoUnit.MINUTES);
    System.out.println(lt4);
    }
}
