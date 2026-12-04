package org.example.solcelleprojekt;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Controls the user interface and handles user selections.
 *
 * The class connects the JavaFX user interface with the program's data
 * and is responsible for loading solar panel data and initializing
 * the available options in the user interface.
 */
public class HelloController {

    private SolarSiteManager solarSiteManager = new SolarSiteManager();

    /*
    Indeholder alle registreringer fra CSV-filen.
    Placeret uden for initialize, så listen kan
    tilgås af alle metoder i controlleren.
     */
    private ArrayList<SolarData> data = new ArrayList<>();

    @FXML
    private ChoiceBox<String> dailyProductionSolarPanelSelector;

    @FXML
    private ChoiceBox<String> monthSelector;

    @FXML
    private ChoiceBox<String> yearSelector;

    @FXML
    private Label placeholderTotalProduktion;

    private DateSelector dateSelector = new DateSelector();

    @FXML
    private DatePicker dailyProductionDatePicker;

    /**
     * Initializes the user interface when the program starts.
     *
     * Loads the solar panel data, creates the solar panel sites
     * and prepares the available options in the user interface.
     */
    @FXML
    public void initialize() throws FileNotFoundException {

        // Opretter et objekt til indlæsning af CSV-filen.
        SolarDataReader solarDataReader = new SolarDataReader();

        // Indlæser alle registreringer én gang ved programmets opstart.
        data.addAll(solarDataReader.readData("Data/solcelle1.csv"));

        // Fordeler registreringerne på de forskellige solcelleanlæg.
        solarSiteManager.createSites(data);

        // Udfylder valgmulighederne i brugerfladen.
        initializeSelectors();

        // Sætter startdatoen til den første dato i datasættet.
        dailyProductionDatePicker.setValue(LocalDate.of(2016, 8, 15));
    }

    /**
     * Initializes the choice boxes in the user interface.
     *
     * Retrieves the solar panel IDs from SolarSiteManager
     * and adds months and years to the relevant choice boxes.
     */
    @FXML
    private void initializeSelectors() {

        // Henter solcelle-ID'er fra SolarSiteManager.
        for (SolarSite site : solarSiteManager.getSolarSites()) {

            dailyProductionSolarPanelSelector.getItems().add(
                    String.valueOf(site.getSiteId())
            );
        }

        // Vælger automatisk det første solcelleanlæg.
        dailyProductionSolarPanelSelector
                .getSelectionModel().selectFirst();

        monthSelector.getItems().addAll(
                "Januar", "Februar", "Marts",
                "April", "Maj", "Juni",
                "Juli", "August", "September",
                "Oktober", "November", "December"
        );

        yearSelector.getItems().addAll(
                "2020", "2021", "2022",
                "2023", "2024", "2025"
        );
    }

    /**
     * Kaldes når brugeren vælger en dato i DatePicker.
     * Gennemgår de indlæste solcelledata og finder
     * registreringer, der matcher den valgte dato.
     *
     * Resultaterne udskrives midlertidigt i konsollen
     * for at teste, om filtreringen fungerer korrekt.
     */
    @FXML
    protected void dailyProductionDateChosen() {

        // Henter den valgte dato fra DatePicker.
        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        // Stopper metoden, hvis brugeren ikke har valgt en dato.
        if (selectedDate == null) {
            return;
        }

        // Gemmer den valgte dato i DateSelector.
        dateSelector.setFilteredDate(selectedDate);

        System.out.println("Valgt dato: " + selectedDate);

        // Tæller registreringer, der tilhører den valgte dato.
        int count = 0;

        // Gennemgår registreringerne i vores ArrayList.
        for (SolarData solarData : data) {

            // Kontrollerer om registreringens dato matcher den valgte dato.
            if (solarData.getSolCelleDate().equals(selectedDate)) {

                // Midlertidig konsoludskrift til test.
                // TODO: Fjernes når data vises i JavaFX.
                System.out.println("Solcelle id: " + solarData.getscID());
                System.out.println("Tidspunkt: " + solarData.getSolCelleTime());
                System.out.println("Produktion: " + solarData.getOnline());

                // Forøger tælleren for hver matchende registrering.
                count++;
            }
        }

        System.out.println("Antal registreringer for valgte dato: " + count);
    }
}