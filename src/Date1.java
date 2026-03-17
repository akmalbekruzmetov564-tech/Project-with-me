import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Date1 {
    static void main() {


        ZonedDateTime now = ZonedDateTime.now(ZoneId.of("Asia/Tashkent"));
        System.out.println(now);
        ZonedDateTime now1 = ZonedDateTime.now(ZoneId.of("Europe/Monaco"));
        System.out.println(now1);

        System.out.println("Hello world");

   /*     for (String availableZoneId : ZoneId.getAvailableZoneIds()) {
            System.out.println(availableZoneId);
        }*/


    }
}
