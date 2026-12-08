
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

public class DailyProductionController {

    private final SolarSiteManager solarSiteManager;

    private final BarChart<String, Number> dailyProductionChart;
    private final ChoiceBox<String> dailyProductionSolarPanelSelector;
    private final DatePicker dailyProductionDatePicker;

    private final Label placeholderTotalProduktion;
    private final Label placeholderGennemsnitTime;
    private final Label placeholderHoejstprod;
    private final Label placeholderHoejstprodTime;

    private boolean updatingSelector;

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

    public void initialize() {

        initializeChart();
        initializeSelectors();
        initializeListeners();

        updateDailyProductionChart();
    }

    // Configures the chart.

    private void initializeChart() {

        dailyProductionChart.setAnimated(false);
        dailyProductionChart.setTitle("Daglig solcelleproduktion");
        dailyProductionChart.setLegendVisible(false);
        dailyProductionChart.setVerticalGridLinesVisible(false);
    }

    // Initializes the date and solar panel selectors.

    private void initializeSelectors() {

        dailyProductionDatePicker.setValue(
                solarSiteManager.getEarliestDate());

        updateSolarPanelSelector();
    }

    // Registers listeners for user selections.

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

    // Updates available solar panels.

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

    // Updates the daily chart and statistics.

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
        double highestProduction = Double.NEGATIVE_INFINITY;
        int highestProductionHour = 0;

        for (int hour = 0; hour < 24; hour++) {

            double production = calculateHourlyProduction(
                    selectedSite, selectedDate, hour);

            totalProduction += production;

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

    // Calculates hourly production.

    private double calculateHourlyProduction(
            SolarSite selectedSite, LocalDate date, int hour) {

        if (selectedSite == null) {

            return solarSiteManager.calculateAllHourlyProduction(
                    date, hour);
        }

        return selectedSite.calculateHourlyProduction(date, hour);
    }

    // Updates the statistics labels.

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

    // Resets statistics labels.

    private void resetStatisticsLabels() {

        placeholderTotalProduktion.setText("-");
        placeholderGennemsnitTime.setText("-");
        placeholderHoejstprod.setText("-");
        placeholderHoejstprodTime.setText("kWh kl. -");
    }

    // Formats production values.

    private String formatProduction(double production) {

        return String.format(
                Locale.forLanguageTag("da-DK"),
                "%.2f",
                production);
    }
}
