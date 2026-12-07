import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class EventLogger {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static int tick = 0;

    public static void log(String source, String event) {
        String time = LocalTime.of(10, 0).plusSeconds(tick * 15L).format(FMT);
        tick++;
        System.out.println("[" + time + "] [" + source + "] " + event);
    }

    public static void reset() {
        tick = 0;
    }
}