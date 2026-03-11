import java.util.Date;
public class CustomSchedule {
    private Date customDate;
    private Date departureTime;
    public CustomSchedule(Date customDate, Date departureTime) {
        this.customDate = customDate;
        this.departureTime = departureTime;
    }
    public Date getCustomDate() {
        return customDate;
    }
    public void setCustomDate(Date customDate) {
        this.customDate = customDate;
    }

    public Date getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }
}