package org.example.solcelleprojekt;


import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.time.LocalDate;

public class HelloController {


    @FXML
    private ChoiceBox<String> dailyProductionSolarPanelSelector;

    @FXML
    DateSelector dateSelector = new DateSelector();
    @FXML
    private DatePicker dailyProductionDatePicker;

    /**
     * Everything in here will be initialized directly on program start.
     */
    @FXML
    public void initialize() {
        initializeSelectors();
        dailyProductionDatePicker.setValue(LocalDate.now());
    }
    //TODO Hent S ID fra filen, og lav dette til valgmuligeder istedet

    @FXML
    private void initializeSelectors() {
        dailyProductionSolarPanelSelector.getItems().addAll("Panel 1", "Panel 2");
        dailyProductionSolarPanelSelector.setValue("Panel 1");
    }


    @FXML
    protected void dailyProductionDateChosen(){
        dateSelector.setFilteredDate(dailyProductionDatePicker.getValue());
    }


}

