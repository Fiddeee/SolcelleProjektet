package org.example.solcelleprojekt;

import java.util.ArrayList;

/**
 * Solar sites can hold multiple energy readings
 *
 * Each site is identified by a site ID and can contain multiple SolarData objects (1..N)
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