import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class datetime {
    public static void main(String[] args) {

        LocalDateTime myObj = LocalDateTime.now();
        System.out.println(myObj);

        LocalDate o = LocalDate.now();
        System.out.println(o);

        LocalTime n = LocalTime.now();
        System.out.println(n);

    }
}