import java.time.LocalTime;

public class ClockDisplay {
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private NumberDisplay seconds;
    private String displayString; // simulates the actual display

    public ClockDisplay() {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        seconds = new NumberDisplay(60);
        setToCurrentTime(); // ambil jam komputer saat dibuat
    }

    /**
     * Update jam ke waktu komputer sekarang
     */
    public void setToCurrentTime() {
        LocalTime now = LocalTime.now();
        hours.setValue(now.getHour());
        minutes.setValue(now.getMinute());
        seconds.setValue(now.getSecond());
        updateDisplay();
    }

    /**
     * Return the current time of this display in the format HH:MM:SS
     */
    public String getTime() {
        return displayString;
    }

    /**
     * Update the internal string that represents the display.
     */
    private void updateDisplay() {
        displayString = hours.getDisplayValue() + ":" +
                        minutes.getDisplayValue() + ":" +
                        seconds.getDisplayValue();
    }
}
