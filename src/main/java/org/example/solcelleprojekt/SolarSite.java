package org.example.solcelleprojekt;

import java.time.LocalDate;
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

    /**
     * Iterates through solar data readings and compare to the wanted time.
     * Used for filtering data in Barcharts from controller.
     *
     * @param solCelleDate represents the date from where the reading has happend.
     * @return returns ArrayList filteredDates, with the readings occurred on the selected date. If list is empty, returns an empty list, and will be handled in the controller.
     */
    public ArrayList<SolarData> filterDates(LocalDate solCelleDate) {

        ArrayList<SolarData> filteredDates = new ArrayList<>();

        for (SolarData reading : readings) {
            if (reading.solCelleDate.compareTo(solCelleDate) == 0) {
                filteredDates.add(reading);
            }
        }
        return filteredDates;
    }

}