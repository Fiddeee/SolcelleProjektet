package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a single measurement of energy production from a solar panel
 *
 * The class stores information about the solar panel ID, date, time and
 * energy production.
 *
 * The data objects are later used to filter and calculate energy production
 * for specific dates, times and solar panels
 */

public class SolarData {
    // Solar panel ID
    public final int scID;

    // Date of production
    public final LocalDate solCelleDate;

    // Time of production
    public final LocalTime solCelleTime;

    // Energy production in kWh
    public final double online;

    public SolarData (int solCelleID,
                      LocalDate solCelleDate,
                      LocalTime solCelleTime,
                      double online) {
        this.scID = solCelleID;
        this.solCelleDate = solCelleDate;
        this.solCelleTime = solCelleTime;
        this.online = online;
    }

    public int getscID() {
        return scID;
    }
    public LocalDate getSolCelleDate() {
        return solCelleDate;
    }
    public LocalTime getSolCelleTime() {
        return solCelleTime;
    }
    public double getOnline() {
        return online;
    }

}