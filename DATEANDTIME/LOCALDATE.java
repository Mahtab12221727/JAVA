package DATEANDTIME;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
public class LOCALDATE {
    public static void main(String[] args) {
        LocalDate ld=LocalDate.now();
        LocalTime lt=LocalTime.now();
        LocalTime lt1=LocalTime.parse("12:12:34");
        LocalDate ld1=LocalDate.parse("2021-02-12");
        LocalDate ld5=LocalDate.parse("2020-02-12");
        //Arithmatic functiona add ,minus,mult
        LocalDate ld2=ld1.plusDays(2);
        //add month
        LocalDate ld3=ld1.plusMonths(2);
        //Add years
        //noe check week name
        DayOfWeek ld4=LocalDate.parse("2024-02-01").getDayOfWeek();
        System.out.println(ld4);
        int mn=LocalDate.parse("2024-10-24").getDayOfYear();
        System.out.println(mn);
        //LocalDate ld3=ld1.plusYears(2);
        //use of chronoUnit;
        // LocalDate m=ld1.minus(2,ChronoUnit.DAYS);
        // LocalDate m1=ld1.minus(2,ChronoUnit.MONTHS);
        // LocalDate m2=ld1.minus(2,ChronoUnit.YEARS);
        // System.out.println(ld);
        // System.out.println(lt);
        // LocalDateTime ldt=LocalDateTime.now();
        // System.out.println(ldt);
        //System.out.println(lt1);
        // System.out.println(ld1);
        // System.out.println(ld2);
        // System.out.println(ld3);
        // System.out.println(m);
        // System.out.println(m1);
        // System.out.println(m2);

    }
}
