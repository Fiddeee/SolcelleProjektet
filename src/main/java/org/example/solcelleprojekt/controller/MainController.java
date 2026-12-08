package org.example.solcelleprojekt.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import org.example.solcelleprojekt.SolarDataReader;
import org.example.solcelleprojekt.SolarSiteManager;

import java.io.FileNotFoundException;

/**
 * The main controller for hello-view.fxml.
 *
 * Loads the solar panel data and initializes the controllers
 * for the daily and monthly production tabs.
 *
 * @see DailyProductionController
 * @see MonthlyProductionController
 */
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

    /**
     * Initializes the controllers after the FXML file has been loaded.
     * Both controllers use the same SolarSiteManager.
     *
     * @throws FileNotFoundException if the data file cannot be found
     */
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

    /**
     * Loads the measurements from the CSV file and creates
     * the solar sites used by both controllers.
     *
     * @throws FileNotFoundException if the data file cannot be found
     */
    private void loadSolarData() throws FileNotFoundException {

        SolarDataReader solarDataReader = new SolarDataReader();

        solarSiteManager.createSites(
                solarDataReader.readData("Data/solcelle2.csv"));
    }
}