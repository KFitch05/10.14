import java.util.Date;
import java.util.GregorianCalendar;

public class MyDate {
    private long elapsedTime;

    public MyDate() {
        this.elapsedTime = System.currentTimeMillis();
    }

    public MyDate(long elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public int getYear() {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(new Date(elapsedTime));
        return calendar.get(GregorianCalendar.YEAR);
    }

    public int getMonth() {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(new Date(elapsedTime));
        return calendar.get(GregorianCalendar.MONTH) + 1;
    }

    public int getDay() {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(new Date(elapsedTime));
        return calendar.get(GregorianCalendar.DAY_OF_MONTH);
    }
}
