package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a single measurement from a solar panel.
 *
 * Stores the ID, date, time and production value of the measurement.
 */
public class SolarData {

    // Solar panel ID
    public final int scID;

    // Date of production
    public final LocalDate solCelleDate;

    // Time of production
    public final LocalTime solCelleTime;

    // Production value from the data file
    public double online;

    /**
     * Creates a new measurement with the given values.
     *
     * @param solCelleID the ID of the solar panel
     * @param solCelleDate the date of the measurement
     * @param solCelleTime the time of the measurement
     * @param online the production value
     */
    public SolarData(int solCelleID,
                     LocalDate solCelleDate,
                     LocalTime solCelleTime,
                     double online) {

        this.scID = solCelleID;
        this.solCelleDate = solCelleDate;
        this.solCelleTime = solCelleTime;
        this.online = online;
    }

    /**
     * @return the ID of the solar panel
     */
    public int getscID() {
        return scID;
    }

    /**
     * @return the date of the measurement
     */
    public LocalDate getSolCelleDate() {
        return solCelleDate;
    }

    /**
     * @return the time of the measurement
     */
    public LocalTime getSolCelleTime() {
        return solCelleTime;
    }

    /**
     * @return the production value from the data file
     */
    public double getOnline() {
        return online;
    }
}