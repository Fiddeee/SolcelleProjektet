
package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * Manages all solar panel sites and their
 * combined energy production.
 */
public class SolarSiteManager {

    private final ArrayList<SolarSite> solarSites =
            new ArrayList<>();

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

    public SolarSite getSiteById(int siteId) {

        for (SolarSite site : solarSites) {
            if (site.getSiteId() == siteId) {
                return site;
            }
        }

        return null;
    }

    public ArrayList<SolarSite> getSolarSites() {
        return new ArrayList<>(solarSites);
    }

    public ArrayList<SolarSite> getSitesByDate(LocalDate date) {

        ArrayList<SolarSite> filteredSites = new ArrayList<>();

        for (SolarSite site : solarSites) {

            if (site.hasReadingsOnDate(date)) {
                filteredSites.add(site);
            }
        }

        return filteredSites;
    }

    public double calculateAllHourlyProduction(
            LocalDate date, int hour) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateHourlyProduction(date, hour);
        }

        return production;
    }

    public double calculateAllDailyProduction(LocalDate date) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateDailyProduction(date);
        }

        return production;
    }

    public double calculateAllMonthlyProduction(YearMonth month) {

        double production = 0;

        for (SolarSite site : solarSites) {
            production += site.calculateMonthlyProduction(month);
        }

        return production;
    }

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
