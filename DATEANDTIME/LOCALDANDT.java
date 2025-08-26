package DATEANDTIME;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.DayOfWeek;
import java.util.Timer.LocalDateTime;
public class LOCALDANDT {
    public static void main(String[] args) {
        LocalDateTime ltd=LocalDateTime.now();
        System.out.println(ltd);
        LocalDateTime ltd1=ltd.minus(1,ChronoUnit.HOURS);
        //add year in date
        LocalDateTime ltd2=ltd.plus(1,ChronoUnit.YEARS);
        System.out.println(ltd2);
        DayOfWeek d=ltd2.getDayOfWeek();
        System.out.println(d);
    }
}
