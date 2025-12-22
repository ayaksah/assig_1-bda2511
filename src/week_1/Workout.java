package week_1;
public class Workout {
    private String type;
    private int durationMinutes;
    private double price;
    private String intensity;

    public Workout(String type, int durationMinutes, double price, String intensity) {
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.price = price;
        this.intensity = intensity;
    }


    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }


    public int getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }


    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }


    public String getIntensity() {
        return intensity;
    }
    public void setIntensity(String intensity) {
        this.intensity = intensity;
    }

    public void extendDuration(int extraMinutes) {
        this.durationMinutes += extraMinutes;
    }

    @Override
    public String toString() {
        return "Workout{type='" + type + "', duration=" + durationMinutes + ", price=" + price + ", intensity='" + intensity + "'}";
    }
}
