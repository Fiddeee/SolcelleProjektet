
package org.example.solcelleprojekt.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import org.example.solcelleprojekt.SolarDataReader;
import org.example.solcelleprojekt.SolarSiteManager;

import java.io.FileNotFoundException;

public class MainController {

    private final SolarSiteManager solarSiteManager =
            new SolarSiteManager();

    private DailyProductionController dailyController;
    private MonthlyProductionController monthlyController;

    // Daily production

    @FXML
    private BarChart<String, Number> dailyProductionChart;

    @FXML
    private ChoiceBox<String> dailyProductionSolarPanelSelector;

    @FXML
    private DatePicker dailyProductionDatePicker;

    @FXML
    private Label placeholderTotalProduktion;

    @FXML
    private Label placeholderGennemsnitTime;

    @FXML
    private Label placeholderHoejstprod;

    @FXML
    private Label placeholderHoejstprodTime;

    // Monthly production

    @FXML
    private BarChart<String, Number> monthlyProductionChart;

    @FXML
    private ChoiceBox<String> monthSelector;

    @FXML
    private ChoiceBox<String> yearSelector;

    @FXML
    public void initialize() throws FileNotFoundException {

        loadSolarData();

        dailyController = new DailyProductionController(
                solarSiteManager,
                dailyProductionChart,
                dailyProductionSolarPanelSelector,
                dailyProductionDatePicker,
                placeholderTotalProduktion,
                placeholderGennemsnitTime,
                placeholderHoejstprod,
                placeholderHoejstprodTime
        );

        monthlyController = new MonthlyProductionController(
                solarSiteManager,
                monthlyProductionChart,
                monthSelector,
                yearSelector
        );

        dailyController.initialize();
        monthlyController.initialize();
    }

    private void loadSolarData() throws FileNotFoundException {

        SolarDataReader solarDataReader = new SolarDataReader();

        solarSiteManager.createSites(
                solarDataReader.readData("Data/solcelle2.csv"));
    }
}
