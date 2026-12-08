
package org.example.solcelleprojekt.controller;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;

import org.example.solcelleprojekt.SolarData;
import org.example.solcelleprojekt.SolarSite;
import org.example.solcelleprojekt.SolarSiteManager;

import java.time.YearMonth;

public class MonthlyProductionController {

    private final SolarSiteManager solarSiteManager;

    private final BarChart<String, Number> monthlyProductionChart;
    private final ChoiceBox<String> monthSelector;
    private final ChoiceBox<String> yearSelector;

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

    public void initialize() {

        initializeChart();
        initializeSelectors();
        initializeListeners();

        updateMonthlyProductionChart();
    }

    // Configures the monthly production chart.

    private void initializeChart() {

        monthlyProductionChart.setAnimated(false);
        monthlyProductionChart.setTitle("Månedlig solcelleproduktion");
        monthlyProductionChart.setLegendVisible(false);
        monthlyProductionChart.setVerticalGridLinesVisible(false);

        monthlyProductionChart.setCategoryGap(3);
        monthlyProductionChart.setBarGap(0);
    }

    // Initializes month and year selectors.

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

        yearSelector.getItems().sort(String::compareTo);

        monthSelector.setValue("Juli");

        yearSelector.getSelectionModel().selectFirst();
    }

    // Registers listeners for month and year selections.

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

    // Updates the monthly production chart.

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
