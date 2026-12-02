package org.example.solcelleprojekt;

import javafx.application.Application;

import java.io.FileNotFoundException;
import java.util.ArrayList;


public class Launcher {
    public static void main(String[] args) throws FileNotFoundException {
        Application.launch(HelloApplication.class, args);
        // Indlæs solcelledata
        /*SolarDataReader solarDataReader = new SolarDataReader();

        ArrayList<SolarData> data =
                solarDataReader.readData("Data/solcelle1.csv");

        // Opret SolarSiteManager
        SolarSiteManager solarSiteManager = new SolarSiteManager();

        // Opret solcelleobjekter ud fra data
        solarSiteManager.createSites(data);

        // Udskriv solcelleobjekter
        for (SolarSite site : solarSiteManager.getSolarSites()) {
            System.out.println("Solcelle ID: " + site.getSiteId());
            System.out.println("Antal målinger: " + site.getReadings().size());
        }
        // data.addAll(solarDataReader.readData("data/solcelle2.tsv"));
        // data.addAll(solarDataReader.readData("data/solcelle3.tsv"));

         */
    }
}
