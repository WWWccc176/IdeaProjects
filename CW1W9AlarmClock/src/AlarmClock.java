public class AlarmClock extends Clock {
    private String alarmSound;
    private int alarmHours;
    private int alarmMinutes;

    //Override
    public AlarmClock(int hours, int minutes, int alarmHours, int alarmMinutes){
        this(hours,minutes,alarmHours,alarmMinutes,"Beep! Beep!");
    }

    public AlarmClock(int hours, int minutes, int alarmHours, int alarmMinutes, String alarmSound) {
        super(hours, minutes);
        Clock.checkHours(alarmHours);
        Clock.checkMinutes(alarmMinutes);
        this.alarmHours = alarmHours;
        this.alarmMinutes = alarmMinutes;
        this.alarmSound = alarmSound;
    }

    //Getter
    public int getAlarmHours() {
        return alarmHours;
    }

    public int getAlarmMinutes() {
        return alarmMinutes;
    }

    public String getAlarmSound() {
        return alarmSound;
    }

    @Override
    public void tick() {
        super.tick();
        if (getHours() == alarmHours && getMinutes() == alarmMinutes) {
            System.out.println(alarmSound);
        }
    }

    private String formatTime(int time) {
        if (time < 10) {
            return "0" + time;
        }
        return String.valueOf(time);
    }

    @Override
    public String toString() {
        return "Time: " + super.toString() + "\nAlarm at: " + formatTime(alarmHours) + ":" + formatTime(alarmMinutes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;

        AlarmClock other = (AlarmClock) obj;

        if (alarmHours != other.alarmHours) return false;
        if (alarmMinutes != other.alarmMinutes) return false;

        if (alarmSound == null) {
            return other.alarmSound == null;
        } else {
            return alarmSound.equals(other.alarmSound);
        }
    }

    @Override
    public int hashCode() {
        int result = super.hashCode(); // get hash
        result = 31 * result + alarmHours;
        result = 31 * result + alarmMinutes;
        result = 31 * result + (alarmSound != null ? alarmSound.hashCode() : 0);
        return result;
    }
}


