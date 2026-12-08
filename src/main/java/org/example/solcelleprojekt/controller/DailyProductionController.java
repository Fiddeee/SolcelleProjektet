package org.example.solcelleprojekt.controller;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import org.example.solcelleprojekt.SolarSite;
import org.example.solcelleprojekt.SolarSiteManager;

import java.time.LocalDate;
import java.util.Locale;

/**
 * Handles the daily production tab.
 *
 * Updates the chart and statistics based on the selected
 * date and solar panel.
 */
public class DailyProductionController {

    private final SolarSiteManager solarSiteManager;

    private final BarChart<String, Number> dailyProductionChart;
    private final ChoiceBox<String> dailyProductionSolarPanelSelector;
    private final DatePicker dailyProductionDatePicker;

    private final Label placeholderTotalProduktion;
    private final Label placeholderGennemsnitTime;
    private final Label placeholderHoejstprod;
    private final Label placeholderHoejstprodTime;

    // Prevents chart updates while the selector is being updated
    private boolean updatingSelector;

    /**
     * Creates the controller using the data and UI elements
     * passed from the MainController.
     *
     * @param solarSiteManager the manager containing the solar sites
     * @param dailyProductionChart the chart for hourly production
     * @param dailyProductionSolarPanelSelector the solar panel selector
     * @param dailyProductionDatePicker the date selector
     * @param placeholderTotalProduktion the label for total production
     * @param placeholderGennemsnitTime the label for average hourly production
     * @param placeholderHoejstprod the label for highest hourly production
     * @param placeholderHoejstprodTime the label for the highest production hour
     */
    public DailyProductionController(
            SolarSiteManager solarSiteManager,
            BarChart<String, Number> dailyProductionChart,
            ChoiceBox<String> dailyProductionSolarPanelSelector,
            DatePicker dailyProductionDatePicker,
            Label placeholderTotalProduktion,
            Label placeholderGennemsnitTime,
            Label placeholderHoejstprod,
            Label placeholderHoejstprodTime) {

        this.solarSiteManager = solarSiteManager;
        this.dailyProductionChart = dailyProductionChart;
        this.dailyProductionSolarPanelSelector =
                dailyProductionSolarPanelSelector;
        this.dailyProductionDatePicker = dailyProductionDatePicker;
        this.placeholderTotalProduktion = placeholderTotalProduktion;
        this.placeholderGennemsnitTime = placeholderGennemsnitTime;
        this.placeholderHoejstprod = placeholderHoejstprod;
        this.placeholderHoejstprodTime = placeholderHoejstprodTime;
    }

    /**
     * Sets up the daily production tab and displays the initial data.
     */
    public void initialize() {

        initializeChart();
        initializeSelectors();
        initializeListeners();

        updateDailyProductionChart();
    }

    /**
     * Sets the appearance of the daily production chart.
     */
    private void initializeChart() {

        dailyProductionChart.setAnimated(false);
        dailyProductionChart.setTitle("Daglig solcelleproduktion");
        dailyProductionChart.setLegendVisible(false);
        dailyProductionChart.setVerticalGridLinesVisible(false);
    }

    /**
     * Sets the earliest available date as the default date
     * and fills the solar panel selector.
     */
    private void initializeSelectors() {

        dailyProductionDatePicker.setValue(
                solarSiteManager.getEarliestDate());

        updateSolarPanelSelector();
    }

    /**
     * Adds listeners that update the chart when the user
     * selects a different date or solar panel.
     */
    private void initializeListeners() {

        dailyProductionDatePicker.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    updateSolarPanelSelector();
                    updateDailyProductionChart();
                }
        );

        dailyProductionSolarPanelSelector.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (!updatingSelector) {
                        updateDailyProductionChart();
                    }
                }
        );
    }

    /**
     * Updates the solar panel selector with the sites that
     * have readings on the selected date.
     *
     * All solar panels are selected by default.
     */
    private void updateSolarPanelSelector() {

        updatingSelector = true;

        try {

            LocalDate selectedDate =
                    dailyProductionDatePicker.getValue();

            dailyProductionSolarPanelSelector.getItems().clear();

            dailyProductionSolarPanelSelector.getItems().add(
                    "Alle solpaneler");

            if (selectedDate != null) {

                for (SolarSite site :
                        solarSiteManager.getSitesByDate(selectedDate)) {

                    dailyProductionSolarPanelSelector.getItems().add(
                            String.valueOf(site.getSiteId()));
                }
            }

            dailyProductionSolarPanelSelector
                    .getSelectionModel().selectFirst();

        } finally {
            updatingSelector = false;
        }
    }

    /**
     * Updates the chart with the production for all 24 hours
     * of the selected date.
     *
     * Also calculates the total and highest hourly production
     * used in the statistics below the chart.
     */
    private void updateDailyProductionChart() {

        dailyProductionChart.getData().clear();

        resetStatisticsLabels();

        String selectedPanel =
                dailyProductionSolarPanelSelector.getValue();

        LocalDate selectedDate =
                dailyProductionDatePicker.getValue();

        if (selectedPanel == null || selectedDate == null) {
            return;
        }

        if (solarSiteManager.getSitesByDate(selectedDate).isEmpty()) {
            return;
        }

        SolarSite selectedSite = null;

        if (!selectedPanel.equals("Alle solpaneler")) {

            selectedSite = solarSiteManager.getSiteById(
                    Integer.parseInt(selectedPanel));

            if (selectedSite == null ||
                    !selectedSite.hasReadingsOnDate(selectedDate)) {
                return;
            }
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        series.setName("Produktion");

        double totalProduction = 0;
        double highestProduction = 0;
        int highestProductionHour = 0;

        for (int hour = 0; hour < 24; hour++) {

            double production = calculateHourlyProduction(
                    selectedSite, selectedDate, hour);

            totalProduction += production;

            // Keeps track of the hour with the highest production
            if (production > highestProduction) {

                highestProduction = production;
                highestProductionHour = hour;
            }

            String interval = String.format(
                    "%02d-%02d", hour, hour + 1);

            series.getData().add(
                    new XYChart.Data<>(interval, production));
        }

        updateStatisticsLabels(
                totalProduction,
                highestProduction,
                highestProductionHour);

        dailyProductionChart.getData().add(series);
    }

    /**
     * Gets the hourly production for the selected solar site.
     * If no specific site is selected, all sites are included.
     *
     * @param selectedSite the selected site, or null for all sites
     * @param date the selected date
     * @param hour the selected hour from 0 to 23
     * @return the hourly production
     */
    private double calculateHourlyProduction(
            SolarSite selectedSite, LocalDate date, int hour) {

        if (selectedSite == null) {

            return solarSiteManager.calculateAllHourlyProduction(
                    date, hour);
        }

        return selectedSite.calculateHourlyProduction(date, hour);
    }

    /**
     * Updates the statistics below the daily production chart.
     * The average is calculated using all 24 hours of the day.
     *
     * @param totalProduction the total production for the day
     * @param highestProduction the highest hourly production
     * @param highestProductionHour the hour with the highest production
     */
    private void updateStatisticsLabels(
            double totalProduction,
            double highestProduction,
            int highestProductionHour) {

        double averageProduction = totalProduction / 24;

        placeholderTotalProduktion.setText(
                formatProduction(totalProduction));

        placeholderGennemsnitTime.setText(
                formatProduction(averageProduction));

        placeholderHoejstprod.setText(
                formatProduction(highestProduction));

        placeholderHoejstprodTime.setText(
                String.format("kWh kl. %02d-%02d",
                        highestProductionHour,
                        highestProductionHour + 1));
    }

    /**
     * Resets the statistics to their default values before
     * new data is displayed.
     */
    private void resetStatisticsLabels() {

        placeholderTotalProduktion.setText("-");
        placeholderGennemsnitTime.setText("-");
        placeholderHoejstprod.setText("-");
        placeholderHoejstprodTime.setText("kWh kl. -");
    }

    /**
     * Formats production values with two decimal places
     * using the Danish number format.
     *
     * @param production the production value to format
     * @return the formatted production value
     */
    private String formatProduction(double production) {

        return String.format(
                Locale.forLanguageTag("da-DK"),
                "%.2f",
                production);
    }
}