import java.sql.Time;
import java.util.Date;

public class WeeklySchedule {
    private int dayOfWeek;
    private Time departureTime;
    public WeeklySchedule(int dayOfWeek, Time departureTime) {
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
    }
    public int getDayOfWeek() {
        return dayOfWeek;
    }
    public Time getDepartureTime() {
        return departureTime;
    }
}
class CustomSchedule {
    private Date customDate;
    private Time departureTime;
    public CustomSchedule(Date customDate, Time departureTime) {
        this.customDate = customDate;
        this.departureTime = departureTime;
    }
    public Date getCustomDate() {
        return customDate;
    }
    public Time getDepartureTime() {
        return departureTime;
    }
}