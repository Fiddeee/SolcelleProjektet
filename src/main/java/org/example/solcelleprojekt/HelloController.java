package org.example.solcelleprojekt;


import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 * Controls the user interface and handles user selections
 *
 * The class connects the JavaFX user interface with the program's data
 * and is responsible for loading solar panel data and initializing
 * the available options in the user interface
 */

public class HelloController {
    private SolarSiteManager solarSiteManager = new SolarSiteManager();

    @FXML
    private ChoiceBox<String> dailyProductionSolarPanelSelector;
    @FXML
    private ChoiceBox<String> monthSelector;

    @FXML
    private ChoiceBox<String> yearSelector;

    @FXML
    private Label placeholderTotalProduktion;


    @FXML
    DateSelector dateSelector = new DateSelector();

    @FXML
    private DatePicker dailyProductionDatePicker;

    /**
     * Initializes the user interface when the program starts
     *
     * Loads the solar panel data, creates the solar panel sites
     * and prepares the available options in the user interface
     */
    @FXML
    public void initialize() throws FileNotFoundException {

        dailyProductionDatePicker.setValue(LocalDate.now());

        SolarDataReader solarDataReader = new SolarDataReader();

        ArrayList<SolarData> data = new ArrayList<>();

        data.addAll(solarDataReader.readData("Data/solcelle1.csv"));

        solarSiteManager.createSites(data);

        initializeSelectors();
    }
    //TODO Hent S ID fra filen, og lav dette til valgmuligeder istedet

    /**
     * Initializes the choice boxes in the user interface
     *
     * Retrieves the solar panel IDs from SolarSiteManager
     * and adds months and years to the relevant choice boxes
     */
    @FXML
    private void initializeSelectors() {
        for (SolarSite site : solarSiteManager.getSolarSites()) {
            dailyProductionSolarPanelSelector.getItems().add(
                    String.valueOf(site.getSiteId())
            );
        }
        dailyProductionSolarPanelSelector.getSelectionModel().selectFirst();
        monthSelector.getItems().addAll("Januar", "Februar", "Marts", "April", "Maj", "Juni", "Juli", "August", "September", "October", "November", "December");
        yearSelector.getItems().addAll("2020", "2021", "2022", "2023", "2024", "2025");



    }

    /**
     * Updates the selected date in DateSelector when the user
     * chooses a date in the user interface
     */
    @FXML
    protected void dailyProductionDateChosen(){
        dateSelector.setFilteredDate(dailyProductionDatePicker.getValue());
    }


}

