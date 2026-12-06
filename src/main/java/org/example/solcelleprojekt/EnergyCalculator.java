package org.example.solcelleprojekt;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * org.example.solcelleprojekt.EnergyCalculator handles calculations of energy production from the solar panel sites
 *
 * The class can filter energy measurements by site and date,
 * as well as calculate the total energy production hour by hour,
 * for a day or for a month
 *
 * The class uses SolarData to retrieve information about the energy production
 * of the solar panel sites
 */


public class EnergyCalculator {
    // Retrieves all energy measurements for a specific site on a specific date
    public ArrayList<SolarData> getHourlyProduction(ArrayList<SolarData> solarData, int siteId, LocalDate solCelleDate){

        // Creates a list to store the measurements matching the selected site and date
        ArrayList<SolarData> hourlyData = new ArrayList<>();

        // Goes through all energy measurements in the provided list
        for (SolarData data : solarData){
            // Checks whether the measurements belong to the selected site and date
            if (data.getscID()==siteId && data.getSolCelleDate().equals(solCelleDate)){
                // Adds the measurement to the list if it meets the conditions
                hourlyData.add(data);
            }
        }

        // Returns the list containing all measurements for the selected site and date
        return hourlyData;
    }

    public double calculateAllHourlyProduction(
            ArrayList<SolarData> solarData,
            LocalDate selectedDate,
            int hour) {

        double hourlyProduction = 0;

        for (SolarData data : solarData) {

            if (data.getSolCelleDate().equals(selectedDate) &&
                    data.getSolCelleTime().getHour() == hour) {

                hourlyProduction += data.getOnline();
            }
        }

        return hourlyProduction;
    }


    // Calculates the total energy production for a specific site during a specific hour
    public double calculateHourlyProduction(
            ArrayList<SolarData> solarData,
            int siteId,
            LocalDate solCelleDate, int hour){

        // Variable to store the total energy production for the selected hour
        double hourlyProduction = 0;

        // Retrieves all measurements for the selected site and date
        ArrayList<SolarData> hourlyData = getHourlyProduction(solarData,siteId,solCelleDate);

        // Goes through the measurements and finds those belonging to the selected hour
        for (SolarData data : hourlyData){
            // Checks whether the measurement's time matches the selected hour
            if (data.getSolCelleTime().getHour() == hour){
                // Adds the measurement's energy production to the total hourly production
                hourlyProduction = hourlyProduction + data.getOnline();
            }
        }

        // Returns the total energy production for the selected hour
        return hourlyProduction;
    }

    // Calculates the total energy production for a specific site on a specific day
    public double calculateDailyProduction(ArrayList<SolarData> solarData, int siteId, LocalDate solCelleDate) {

        // Variable to store the total daily production
        double dailyProduction = 0;

        // Retrieves all measurements for the selected site and date
        ArrayList<SolarData> hourlyData = getHourlyProduction(solarData, siteId,solCelleDate);

        // Goes through all measurements and adds the energy production together
        for (SolarData data : hourlyData) {
            dailyProduction = dailyProduction + data.getOnline();
        }

        // Returns the total energy production for the day
        return dailyProduction;


    }

    // Calculates the total energy production for a specific site during a specific month
    public double calculateMonthlyProduction(ArrayList<SolarData> solarData, int siteId, YearMonth month){

        // Variable to store the total monthly production
        double monthlyProduction = 0;

        // Goes through all energy measurements
        for (SolarData data : solarData) {

            // Checks whether the measurement belongs to the selected site and month
            if (data.getscID() == siteId && YearMonth.from(data.getSolCelleDate()).equals(month)) {

                // Adds the measurement's production to the total monthly production
                monthlyProduction = monthlyProduction + data.getOnline();

            }
        }
        // Returns the total energy production for the month
        return monthlyProduction;
    }
}