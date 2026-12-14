import java.time.LocalDate;

public interface Schedulable {
    boolean isAvailable(LocalDate date, String time);
}
