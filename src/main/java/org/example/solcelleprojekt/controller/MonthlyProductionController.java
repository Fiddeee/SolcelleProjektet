package org.example.solcelleprojekt.controller;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;

import org.example.solcelleprojekt.SolarData;
import org.example.solcelleprojekt.SolarSite;
import org.example.solcelleprojekt.SolarSiteManager;

import java.time.YearMonth;
import java.util.Collections;

/**
 * Handles the monthly production tab.
 *
 * Displays the production of each solar site based on
 * the month and year selected by the user.
 */
public class MonthlyProductionController {

    private final SolarSiteManager solarSiteManager;

    private final BarChart<String, Number> monthlyProductionChart;
    private final ChoiceBox<String> monthSelector;
    private final ChoiceBox<String> yearSelector;

    /**
     * Creates the controller using the data and UI elements
     * passed from the MainController.
     *
     * @param solarSiteManager the manager containing the solar sites
     * @param monthlyProductionChart the chart for monthly production
     * @param monthSelector the selector for months
     * @param yearSelector the selector for years
     */
    public MonthlyProductionController(
            SolarSiteManager solarSiteManager,
            BarChart<String, Number> monthlyProductionChart,
            ChoiceBox<String> monthSelector,
            ChoiceBox<String> yearSelector) {

        this.solarSiteManager = solarSiteManager;
        this.monthlyProductionChart = monthlyProductionChart;
        this.monthSelector = monthSelector;
        this.yearSelector = yearSelector;
    }

    /**
     * Sets up the monthly production tab and displays the initial data.
     */
    public void initialize() {

        initializeChart();
        initializeSelectors();
        initializeListeners();

        updateMonthlyProductionChart();
    }

    /**
     * Sets the appearance of the monthly production chart.
     */
    private void initializeChart() {

        monthlyProductionChart.setAnimated(false);
        monthlyProductionChart.setTitle("Månedlig solcelleproduktion");
        monthlyProductionChart.setLegendVisible(false);
        monthlyProductionChart.setVerticalGridLinesVisible(false);

        monthlyProductionChart.setCategoryGap(3);
        monthlyProductionChart.setBarGap(0);
    }

    /**
     * Fills the month selector with all months and the year
     * selector with the years found in the loaded measurements.
     *
     * July and the earliest available year are selected by default.
     */
    private void initializeSelectors() {

        monthSelector.getItems().addAll(
                "Januar", "Februar", "Marts",
                "April", "Maj", "Juni",
                "Juli", "August", "September",
                "Oktober", "November", "December"
        );

        for (SolarSite site : solarSiteManager.getSolarSites()) {

            for (SolarData reading : site.getReadings()) {

                String year = String.valueOf(
                        reading.getSolCelleDate().getYear());

                if (!yearSelector.getItems().contains(year)) {

                    yearSelector.getItems().add(year);
                }
            }
        }

        Collections.sort(yearSelector.getItems());

        monthSelector.setValue("Juli");

        yearSelector.getSelectionModel().selectFirst();
    }

    /**
     * Adds listeners that update the chart when the user
     * selects a different month or year.
     */
    private void initializeListeners() {

        monthSelector.valueProperty().addListener(
                (observable, oldValue, newValue) ->
                        updateMonthlyProductionChart()
        );

        yearSelector.valueProperty().addListener(
                (observable, oldValue, newValue) ->
                        updateMonthlyProductionChart()
        );
    }

    /**
     * Calculates and displays the production of each solar site
     * for the selected month and year.
     *
     * Only sites with a production greater than zero are displayed.
     */
    private void updateMonthlyProductionChart() {

        monthlyProductionChart.getData().clear();

        if (monthSelector.getValue() == null ||
                yearSelector.getValue() == null) {
            return;
        }

        int month =
                monthSelector.getSelectionModel().getSelectedIndex() + 1;

        int year = Integer.parseInt(yearSelector.getValue());

        YearMonth selectedMonth = YearMonth.of(year, month);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        series.setName("Samlet produktion (kWh)");

        for (SolarSite site : solarSiteManager.getSolarSites()) {

            double production =
                    site.calculateMonthlyProduction(selectedMonth);

            if (production > 0) {

                series.getData().add(
                        new XYChart.Data<>(
                                String.valueOf(site.getSiteId()),
                                production));
            }
        }

        monthlyProductionChart.getData().add(series);
    }
}