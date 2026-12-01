import java.util.ArrayList;

/**
 * Solar Sites can hold multiple energy readings.
 * 1..N
 *
 * Uses: EnergyReading.java
 */
public class SolarSite {

    private int siteId;
    private ArrayList<EnergyReading> readings;

    public SolarSite(int siteId) {
        this.siteId = siteId;
        this.readings = new ArrayList<>();
    }

    public void addReading(EnergyReading reading) {
        readings.add(reading);
    }

    public int getSiteId() {
        return siteId;
    }

    public ArrayList<EnergyReading> getReadings() {
        return readings;
    }
}