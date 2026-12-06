package org.example.solcelleprojekt;


import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.YearMonth;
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
    private EnergyCalculator energyCalculator = new EnergyCalculator();
    ArrayList<SolarData> data = new ArrayList<>();

    @FXML
    private BarChart<String, Number> dailyProductionChart;

    @FXML
    private BarChart<String, Number> monthlyProductionChart;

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

    @FXML
    private Button show;

    /**
     * Initializes the user interface when the program starts
     *
     * Loads the solar panel data, creates the solar panel sites
     * and prepares the available options in the user interface
     */
    @FXML
    public void initialize() throws FileNotFoundException {
        dailyProductionChart.setAnimated(false);
        monthlyProductionChart.setAnimated(false);

        dailyProductionDatePicker.setValue(LocalDate.now());

        SolarDataReader solarDataReader = new SolarDataReader();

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

    @FXML
    protected void onShowButtonClick(){
        updateDailyProductionChart();
    }

    protected void updateDailyProductionChart(){
        dailyProductionChart.getData().clear();

        if (dailyProductionSolarPanelSelector.getValue() == null ||
                dailyProductionDatePicker.getValue() == null){
            return;
        }

        int siteId = Integer.parseInt(dailyProductionSolarPanelSelector.getValue());

        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Produktion");

        for (int hour = 0; hour < 24; hour++){
            double production = energyCalculator.calculateHourlyProduction(
                    data, siteId, selectedDate, hour);

            series.getData().add(new XYChart.Data<>(hour + ":00", production));

        }

        dailyProductionChart.getData().add(series);
    }

    @FXML
    protected void onShowMonthlyProductionClick(){
        updateMonthlyProductionChart();
    }

    protected void updateMonthlyProductionChart(){
        monthlyProductionChart.getData().clear();

        if (monthSelector.getValue() == null || yearSelector.getValue() == null){
            return;
        }

        int month = monthSelector.getSelectionModel().getSelectedIndex()+1;
        int year = Integer.parseInt(yearSelector.getValue());

        YearMonth selectedMonth = YearMonth.of(year, month);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Samlet produktion (kWh)");

        for (SolarSite site : solarSiteManager.getSolarSites()){
            double production = energyCalculator.calculateMonthlyProduction(
                    data, site.getSiteId(), selectedMonth);

            series.getData().add(new XYChart.Data<>(String.valueOf(site.getSiteId()),production));

        }
        monthlyProductionChart.getData().add(series);
    }



}

