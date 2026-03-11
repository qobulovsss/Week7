import java.util.Date;
public class WeeklySchedule {
    private int dayOfWeek;
    private Date departureTime;

    public WeeklySchedule(int dayOfWeek, Date departureTime) {
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
    }
    public int getDayOfWeek() {
        return dayOfWeek;
    }
    public void setDayOfWeek(int dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public Date getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }
}

