package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * Manages all solar panel sites and their combined production.
 *
 * Groups the readings by their site ID and makes it possible
 * to calculate production across multiple solar sites.
 *
 * @see SolarSite
 * @see SolarData
 */
public class SolarSiteManager {

    private final ArrayList<SolarSite> solarSites =
            new ArrayList<>();

    /**
     * Creates solar sites from the given list of measurements.
     * Readings with the same ID are added to the same site.
     * Previously loaded sites are removed.
     *
     * @param data the list of measurements from the data file
     */
    public void createSites(ArrayList<SolarData> data) {

        solarSites.clear();

        for (SolarData reading : data) {

            int siteId = reading.getscID();

            SolarSite site = getSiteById(siteId);

            if (site == null) {
                site = new SolarSite(siteId);
                solarSites.add(site);
            }

            site.addReading(reading);
        }
    }

    /**
     * Finds a solar site using its ID.
     *
     * @param siteId the ID to search for
     * @return the matching solar site, or null if not found
     */
    public SolarSite getSiteById(int siteId) {

        for (SolarSite site : solarSites) {
            if (site.getSiteId() == siteId) {
                return site;
            }
        }

        return null;
    }

    /**
     * @return a copy of the list of solar sites
     */
    public ArrayList<SolarSite> getSolarSites() {
        return new ArrayList<>(solarSites);
    }

    /**
     * Finds all solar sites with readings on the selected date.
     *
     * @param date the selected date
     * @return a list of sites with readings on the date
     */
    public ArrayList<SolarSite> getSitesByDate(LocalDate date) {

        ArrayList<SolarSite> filteredSites = new ArrayList<>();

        for (SolarSite site : solarSites) {

            if (site.hasReadingsOnDate(date)) {
                filteredSites.add(site);
            }
        }

        return filteredSites;
    }

    /**
     * Calculates the combined hourly production of all solar sites.
     *
     * @param date the selected date
     * @param hour the selected hour from 0 to 23
     * @return the total hourly production of all sites
     */
    public double calculateAllHourlyProduction(
            LocalDate date, int hour) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateHourlyProduction(date, hour);
        }

        return production;
    }

    /**
     * Calculates the combined daily production of all solar sites.
     *
     * @param date the selected date
     * @return the total daily production of all sites
     */
    public double calculateAllDailyProduction(LocalDate date) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateDailyProduction(date);
        }

        return production;
    }

    /**
     * Calculates the combined monthly production of all solar sites.
     *
     * @param month the selected month and year
     * @return the total monthly production of all sites
     */
    public double calculateAllMonthlyProduction(YearMonth month) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateMonthlyProduction(month);
        }

        return production;
    }

    /**
     * Finds the earliest date in the loaded measurements.
     * This date is used as the default date in the program.
     *
     * @return the earliest date, or null if no readings exist
     */
    public LocalDate getEarliestDate() {

        LocalDate earliestDate = null;

        for (SolarSite site : solarSites) {

            for (SolarData reading : site.getReadings()) {

                LocalDate date = reading.getSolCelleDate();

                if (earliestDate == null || date.isBefore(earliestDate)) {
                    earliestDate = date;
                }
            }
        }

        return earliestDate;
    }
}