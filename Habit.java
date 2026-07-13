public class Habit {
    private String name;
    private int streak;
    private int points;
    private int startTime;
    private int endTime;

    public Habit(String name, int startTime, int endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.streak = 0;
        this.points = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getStartTime() {
        return startTime;
    }

    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public void setEndTime(int endTime) {
        this.endTime = endTime;
    }

    public boolean isTimeInRange(int currentTime) {
        if (startTime <= endTime) {
            return currentTime >= startTime && currentTime <= endTime;
        } else {
            // Handles overnight ranges, e.g. 2200-0600
            return currentTime >= startTime || currentTime <= endTime;
        }
    }

    @Override
    public String toString() {
        return name + " (" + String.format("%04d", startTime) + "-" + String.format("%04d", endTime) + ") | Streak: " + streak + " | Points: " + points;
    }
}
