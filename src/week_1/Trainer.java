package week_1;

public class Trainer {
    private String name;
    private String specialization;
    private int experienceYears;
    private double hourlyRate;

    public Trainer(String name, String specialization, int experienceYears, double hourlyRate) {
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.hourlyRate = hourlyRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public boolean isExperienced() {
        return experienceYears > 5;
    }

    public void applyBonus(double bonus) {
        if (isExperienced()) {
            this.hourlyRate += bonus;
        }
    }
    @Override
    public String toString() {
        return "Trainer{name='" + name + "', spec='" + specialization + "', exp=" + experienceYears + ", rate=" + hourlyRate + "}";

    }
}
