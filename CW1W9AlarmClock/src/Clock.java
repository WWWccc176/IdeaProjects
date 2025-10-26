public class Clock {
    
    private int hours;
    private int minutes;
    
    public Clock(int hours, int minutes) {
        checkHours(hours);
        this.hours = hours;
        checkMinutes(minutes);
        this.minutes = minutes;
    }
    
    protected static void checkHours(int hours) {
        if (hours < 0 || hours > 23) {
            throw new IllegalArgumentException("Hours must be between 0 and 23 included");
        }
    }
    
    protected static void checkMinutes(int minutes) {
        if (minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Minutes must be between 0 and 59 included");
        }
    }

    //getter
    public int getHours() {
        return hours;
    }
    
    public int getMinutes() {
        return minutes;
    }
    
    public void tick() {
        minutes++;
        if (minutes==60) {
            minutes=0;
            hours++;
            if (hours==24) {
                hours=0;
            }
        }
    }
    
    private String addZero(int toAdd) {
        if (toAdd < 10) {
            return "0"+toAdd;
        }
        return String.valueOf(toAdd);
    }
    
    @Override
    public String toString() {
        return addZero(hours) + ":" + addZero(minutes);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + this.hours;
        hash = 23 * hash + this.minutes;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Clock other = (Clock) obj;
        return this.hours == other.hours && this.minutes == other.minutes;
    }

}
