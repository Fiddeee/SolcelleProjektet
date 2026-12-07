
package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * Represents an individual solar panel site.
 * Each site contains its own energy measurements
 * and calculates its hourly, daily and monthly production.
 */
public class SolarSite {

    private final int siteId;
    private final ArrayList<SolarData> readings;

    public SolarSite(int siteId) {
        this.siteId = siteId;
        this.readings = new ArrayList<>();
    }

    public int getSiteId() {
        return siteId;
    }

    public void addReading(SolarData reading) {
        if (reading.getscID() != siteId) {
            throw new IllegalArgumentException(
                    "Reading belongs to another solar site");
        }

        readings.add(reading);
    }

    public ArrayList<SolarData> getReadings() {
        return new ArrayList<>(readings);
    }

    // Returns all readings for the selected date.
    public ArrayList<SolarData> filterDates(LocalDate date) {

        ArrayList<SolarData> filteredDates = new ArrayList<>();

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)) {
                filteredDates.add(reading);
            }
        }

        return filteredDates;
    }

    // Calculates production for a specific hour.
    public double calculateHourlyProduction(
            LocalDate date, int hour) {

        double production = 0;

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)
                    && reading.getSolCelleTime().getHour() == hour) {

                production += reading.getOnline();
            }
        }

        return production/1000;
    }

    // Calculates total production for a specific day.
    public double calculateDailyProduction(LocalDate date) {

        double production = 0;

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)) {
                production += reading.getOnline();
            }
        }

        return production/1000;
    }

    // Calculates total production for a specific month.
    public double calculateMonthlyProduction(YearMonth month) {

        double production = 0;

        for (SolarData reading : readings) {
            if (YearMonth.from(reading.getSolCelleDate())
                    .equals(month)) {

                production += reading.getOnline();
            }
        }

        return production/1000;
    }

    // Checks whether the site has readings on a given date.
    public boolean hasReadingsOnDate(LocalDate date) {

        for (SolarData reading : readings) {

            if (reading.getSolCelleDate().equals(date)) {
                return true;
            }
        }

        return false;
    }
}
