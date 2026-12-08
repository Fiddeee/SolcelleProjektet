package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * Represents an individual solar panel site.
 *
 * Each site contains its own measurements and calculates
 * its hourly, daily and monthly production.
 */
public class SolarSite {

    private final int siteId;
    private final ArrayList<SolarData> readings;

    /**
     * Creates a solar site with an empty list of readings.
     *
     * @param siteId the ID of the solar site
     */
    public SolarSite(int siteId) {
        this.siteId = siteId;
        this.readings = new ArrayList<>();
    }

    /**
     * @return the ID of the solar site
     */
    public int getSiteId() {
        return siteId;
    }

    /**
     * Adds a measurement to the solar site.
     * The measurement must belong to the same site.
     *
     * @param reading the measurement to be added
     * @throws IllegalArgumentException if the reading belongs
     *         to another solar site
     */
    public void addReading(SolarData reading) {

        if (reading.getscID() != siteId) {
            throw new IllegalArgumentException(
                    "Reading belongs to another solar site");
        }

        readings.add(reading);
    }

    /**
     * Returns a copy of the list so the original list
     * cannot be modified directly.
     *
     * @return a copy of the list of readings
     */
    public ArrayList<SolarData> getReadings() {
        return new ArrayList<>(readings);
    }

    /**
     * Filters the readings by the selected date.
     *
     * @param date the date to filter by
     * @return a list of readings matching the date
     */
    public ArrayList<SolarData> filterDates(LocalDate date) {

        ArrayList<SolarData> filteredDates = new ArrayList<>();

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)) {
                filteredDates.add(reading);
            }
        }

        return filteredDates;
    }

    /**
     * Calculates the production for a specific hour on a given date.
     *
     * @param date the selected date
     * @param hour the selected hour from 0 to 23
     * @return the sum of matching production values divided by 1000,
     *         or 0 if no readings are found
     */
    public double calculateHourlyProduction(
            LocalDate date, int hour) {

        double production = 0;

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)
                    && reading.getSolCelleTime().getHour() == hour) {

                production += reading.getOnline();
            }
        }

        return production / 1000;
    }

    /**
     * Calculates the total production for a specific date.
     *
     * @param date the selected date
     * @return the sum of daily production values divided by 1000,
     *         or 0 if no readings are found
     */
    public double calculateDailyProduction(LocalDate date) {

        double production = 0;

        for (SolarData reading : readings) {
            if (reading.getSolCelleDate().equals(date)) {
                production += reading.getOnline();
            }
        }

        return production / 1000;
    }

    /**
     * Calculates the total production for a specific month.
     *
     * @param month the selected month and year
     * @return the sum of monthly production values divided by 1000,
     *         or 0 if no readings are found
     */
    public double calculateMonthlyProduction(YearMonth month) {

        double production = 0;

        for (SolarData reading : readings) {
            if (YearMonth.from(reading.getSolCelleDate())
                    .equals(month)) {

                production += reading.getOnline();
            }
        }

        return production / 1000;
    }

    /**
     * Checks if the solar site has any readings on the given date.
     *
     * @param date the date to check
     * @return true if readings exist on the date, otherwise false
     */
    public boolean hasReadingsOnDate(LocalDate date) {

        for (SolarData reading : readings) {

            if (reading.getSolCelleDate().equals(date)) {
                return true;
            }
        }

        return false;
    }
}