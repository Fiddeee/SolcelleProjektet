package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class SolarData {
    //solcelle id
    public final int scID;
    //dato for produktion
    public final LocalDate solCelleDate;
    //Tidspunkt af produktion
    public final LocalTime solCelleTime;
    //Energi produktion i kWh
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