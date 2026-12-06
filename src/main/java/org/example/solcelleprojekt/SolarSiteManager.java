package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.util.ArrayList;

public class SolarSiteManager {

    private ArrayList<SolarSite> solarSites = new ArrayList<>();

    public void createSites(ArrayList<SolarData> data) {

        for (SolarData solarData : data) {

            int siteId = solarData.getscID();
            boolean siteExists = false;

            for (SolarSite site : solarSites) {

                if (site.getSiteId() == siteId) {
                    site.addReading(solarData);
                    siteExists = true;
                    break;
                }
            }

            if (!siteExists) {
                SolarSite newSite = new SolarSite(siteId);
                newSite.addReading(solarData);
                solarSites.add(newSite);
            }
        }
    }

    public ArrayList<SolarSite> getSolarSites() {

        return solarSites;
    }


}