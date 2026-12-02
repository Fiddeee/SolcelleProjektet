import org.example.solcelleprojekt.SolarData;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * EnergyCalculator håndterer beregninger af energiproduktionen fra solcelleanlæggene.
 *
 * Klassen kan filtrere energimålinger efter site og dato samt beregne den samlede produktion
 * for en dag eller måned.
 *
 * Bruger klassen SolarData til at hente oplysninger om solcelleanlæggenes energiproduktion.
 */


public class EnergyCalculator {
    // Henter energiproduktionen time for time for et bestemt site og en bestemt dato
    public ArrayList<SolarData> getHourlyProduction(ArrayList<SolarData> solarData, int siteId, LocalDate solCelleDate){

        // Opretter en liste til målingerne for det valgte site og dato
        ArrayList<SolarData> hourlyData = new ArrayList<>();

        // Gennemgår alle energimålinger
        for (SolarData data : solarData){
            // Kontrollerer om målingen tilhører det valgte site og dato
            if (data.getscID()==siteId && data.getSolCelleDate().equals(solCelleDate)){
                // Tilføjer målingen til ArrayList
                hourlyData.add(data);
            }
        }
        return hourlyData;
    }

    //Beregner den samlede energiproduktion for et bestemt solcelleanlæg på en bestemt dag.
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

    //Beregner den samlede energiproduktion for et bestemt solcelleanlæg i en bestemt måned.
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