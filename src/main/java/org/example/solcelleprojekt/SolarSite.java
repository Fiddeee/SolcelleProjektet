package org.example.solcelleprojekt;

import java.util.ArrayList;

/**
 * Solar Sites can hold multiple energy readings.
 * 1..N
 *
 * Uses: org.example.solcelleprojekt.SolarData.java
 */
public class SolarSite {

    private int siteId;
    private ArrayList<SolarData> readings;

    public SolarSite(int siteId) {
        this.siteId = siteId;
        this.readings = new ArrayList<>();
    }

    public void addReading(SolarData reading) {
        readings.add(reading);
    }

    public int getSiteId() {
        return siteId;
    }

    public ArrayList<SolarData> getReadings() {
        return readings;
    }
}