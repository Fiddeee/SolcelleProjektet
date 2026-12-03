import org.example.solcelleprojekt.SolarData;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * EnergyCalculator håndterer beregninger af energiproduktionen fra solcelleanlæggene.
 *
 * Klassen kan filtrere energimålinger efter site og dato
 * samt beregne den samlede energiproduktion time for time,
 * for en dag eller for en måned.
 *
 * Klassen anvender SolarData til at hente oplysninger om solcelleanlæggenes energiproduktion.
 */


public class EnergyCalculator {
    // Henter alle energimålinger for et bestemt site på en bestemt dato
    public ArrayList<SolarData> getHourlyProduction(ArrayList<SolarData> solarData, int siteId, LocalDate solCelleDate){

        // Opretter en liste til at gemme de målinger, der matcher det valgte site og dato
        ArrayList<SolarData> hourlyData = new ArrayList<>();

        // Gennemgår alle energimålinger i den modtagne liste
        for (SolarData data : solarData){
            // Kontrollerer om målingerne tilhører det valgte site og dato
            if (data.getscID()==siteId && data.getSolCelleDate().equals(solCelleDate)){
                // Tilføjer målingen til listen, hvis den opfylder betingelserne
                hourlyData.add(data);
            }
        }
        // Returnerer listen med alle målinger for det valgte site og dato
        return hourlyData;
    }


    // Beregner den samlede energiproduktion for et bestemt site på en bestemt time
    public double calculateHourlyProduction(
            ArrayList<SolarData> solarData,
            int siteId,
            LocalDate solCelleDate, int hour){

        // Variabel til at gemme den samlede energiproduktion for den valgte time
        double hourlyProduction = 0;

        //Henter alle målinger fra den valgte site og dato
        ArrayList<SolarData> hourlyData = getHourlyProduction(solarData,siteId,solCelleDate);

        // Gennemgår målingerne og finder dem, der tilhører den valgte time
        for (SolarData data : hourlyData){
            // Kontrollerer om målingens klokkeslæt svarer til den valgte time
            if (data.getSolCelleTime().getHour() == hour){
                // Lægger målingens energiproduktion til den samlede timeproduktion
                hourlyProduction = hourlyProduction + data.getOnline();
            }
        }

        // Returnerer den samlede energiproduktion for den valgte time
        return hourlyProduction;
    }

    // Beregner den samlede energiproduktion for et bestemt site på en bestemt dag
    public double calculateDailyProduction(ArrayList<SolarData> solarData, int siteId, LocalDate solCelleDate) {

        // Variabel til at gemme den samlede dagsproduktion
        double dailyProduction = 0;

        // Henter alle målinger for det valgte site og dato
        ArrayList<SolarData> hourlyData = getHourlyProduction(solarData, siteId,solCelleDate);

        // Gennemgår alle målinger og lægger produktionen sammen
        for (SolarData data : hourlyData) {
            dailyProduction = dailyProduction + data.getOnline();
        }

        // Returnerer den samlede produktion for dagen
        return dailyProduction;


    }

    //Beregner den samlede energiproduktion for et bestemt site i en bestemt måned.
    public double calculateMonthlyProduction(ArrayList<SolarData> solarData, int siteId, YearMonth month){

        // Variabel til at gemme den samlede månedsproduktion
        double monthlyProduction = 0;

        // Gennemgår alle energimålinger
        for (SolarData data : solarData) {

            // Kontrollerer om målingen tilhører det valgte site og måned
            if (data.getscID() == siteId && YearMonth.from(data.getSolCelleDate()).equals(month)) {

                // Lægger målingens produktion til den samlede månedsproduktion
                monthlyProduction = monthlyProduction + data.getOnline();

            }
        }
        // Returnerer den samlede produktion for måneden
        return monthlyProduction;
    }
}