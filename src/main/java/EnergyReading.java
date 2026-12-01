import java.time.LocalDate;

public class EnergyReading {
    /**
     * Symbolizes a energy reading from the document.
     *
     *
     */
    private LocalDate date;
    private int hour;
    private double energy;

    public EnergyReading(LocalDate date, int hour, double energy) {
        this.date = date;
        this.hour = hour;
        this.energy = energy;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getHour() {
        return hour;
    }

    public double getEnergy() {
        return energy;
    }
}