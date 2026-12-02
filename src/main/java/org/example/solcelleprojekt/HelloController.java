package org.example.solcelleprojekt;


import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

public class HelloController {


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
     * Everything in here will be initialized directly on program start.
     */
    @FXML
    public void initialize() throws FileNotFoundException {
        initializeSelectors();
        dailyProductionDatePicker.setValue(LocalDate.now());
        SolarDataReader solarDataReader = new SolarDataReader();

        ArrayList<SolarData> data = new ArrayList<>();

        data.addAll(solarDataReader.readData("data/solcelle1.csv"));

    }
    //TODO Hent S ID fra filen, og lav dette til valgmuligeder istedet

    @FXML
    private void initializeSelectors() {
        dailyProductionSolarPanelSelector.getItems().addAll("Panel 1", "Panel 2");
        dailyProductionSolarPanelSelector.setValue("Panel 1");
        monthSelector.getItems().addAll("Januar", "Februar", "Marts", "April", "Maj", "Juni", "Juli", "August", "September", "October", "November", "December");
        yearSelector.getItems().addAll("2020", "2021", "2022", "2023", "2024", "2025");



    }


    @FXML
    protected void dailyProductionDateChosen(){
        dateSelector.setFilteredDate(dailyProductionDatePicker.getValue());
    }


}

