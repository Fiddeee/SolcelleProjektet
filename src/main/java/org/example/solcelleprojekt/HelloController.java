
package org.example.solcelleprojekt;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

/**
 * Controls the user interface and handles user selections.
 *
 * The class connects the JavaFX user interface with the program's data
 * and is responsible for loading solar panel data and initializing
 * the available options in the user interface.
 */
public class HelloController {

    private final SolarSiteManager solarSiteManager = new SolarSiteManager();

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
    private DatePicker dailyProductionDatePicker;

    /**
     * Initializes the user interface when the program starts.
     *
     * Loads the solar panel data, creates the solar panel sites
     * and prepares the available options in the user interface.
     */
    @FXML
    public void initialize() throws FileNotFoundException {

        dailyProductionChart.setAnimated(false);
        monthlyProductionChart.setAnimated(false);

        // Opretter et objekt til indlæsning af CSV-filen.
        SolarDataReader solarDataReader = new SolarDataReader();

        // Indlæser alle registreringer én gang ved programmets opstart.
        ArrayList<SolarData> data =
                solarDataReader.readData("Data/solcelle2.csv");

        // Fordeler registreringerne på de forskellige solcelleanlæg.
        solarSiteManager.createSites(data);

        // Udfylder valgmulighederne i brugerfladen.
        initializeSelectors();

        // Sætter startdatoen.
        dailyProductionDatePicker.setValue(
                solarSiteManager.getEarliestDate());

        updateSolarPanelSelector();

        // Opdaterer diagrammet, når brugeren vælger en ny dato.
        dailyProductionDatePicker.valueProperty().addListener(
                (observable, oldValue, newValue) -> {
                    updateSolarPanelSelector();
                    updateDailyProductionChart();
                }
        );

        // Opdaterer diagrammet, når brugeren vælger et solpanel.
        dailyProductionSolarPanelSelector.valueProperty().addListener(
                (observable, oldValue, newValue) -> {
                    updateDailyProductionChart();
                }
        );

        // Viser diagrammet automatisk ved programmets opstart.
        updateDailyProductionChart();

        // Opdaterer diagrammet ved ændring af måned.
        monthSelector.valueProperty().addListener(
                (observable, oldValue, newValue) -> {
                    updateMonthlyProductionChart();
                }
        );

        // Opdaterer diagrammet ved ændring af årstal.
        yearSelector.valueProperty().addListener(
                (observable, oldValue, newValue) -> {
                    updateMonthlyProductionChart();
                }
        );

        // Viser månedlig produktion ved programmets opstart.
        updateMonthlyProductionChart();
    }

    /**
     * Updates the available solar sites for the selected date.
     */
    private void updateSolarPanelSelector() {

        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        // Fjerner de tidligere valgmuligheder.
        dailyProductionSolarPanelSelector.getItems().clear();

        // Tilføjer muligheden for at vælge alle solpaneler.
        dailyProductionSolarPanelSelector.getItems().add("Alle solpaneler");

        if (selectedDate != null) {

            // Henter de solcelleanlæg, der har målinger på den valgte dato.
            for (SolarSite site : solarSiteManager.getSitesByDate(selectedDate)) {

                String siteId = String.valueOf(site.getSiteId());

                dailyProductionSolarPanelSelector.getItems().add(siteId);
            }
        }

        // Vælger alle solpaneler som standard.
        dailyProductionSolarPanelSelector.getSelectionModel().selectFirst();
    }

    /**
     * Initializes the choice boxes in the user interface.
     *
     * Retrieves available years from the solar sites
     * and adds months and years to the relevant choice boxes.
     */
    @FXML
    private void initializeSelectors() {

        // Tilføjer alle måneder.
        monthSelector.getItems().addAll(
                "Januar", "Februar", "Marts",
                "April", "Maj", "Juni",
                "Juli", "August", "September",
                "Oktober", "November", "December"
        );

        // Gennemgår alle solcelleanlæg.
        for (SolarSite site : solarSiteManager.getSolarSites()) {

            // Gennemgår målingerne for det enkelte anlæg.
            for (SolarData reading : site.getReadings()) {

                String year = String.valueOf(
                        reading.getSolCelleDate().getYear());

                // Undgår at tilføje samme årstal flere gange.
                if (!yearSelector.getItems().contains(year)) {
                    yearSelector.getItems().add(year);
                }
            }
        }

        // Sorterer årstallene i stigende rækkefølge.
        yearSelector.getItems().sort(String::compareTo);

        // Vælger standardværdier.
        monthSelector.setValue("Juli");
        yearSelector.getSelectionModel().selectFirst();
    }

    /**
     * Returns the date selected by the user.
     */
    @FXML
    protected LocalDate dailyProductionDateChosen() {
        return dailyProductionDatePicker.getValue();
    }

    @FXML
    protected void onShowButtonClick() {
        updateDailyProductionChart();
    }

    /**
     * Updates the daily production chart.
     */
    @FXML
    protected void updateDailyProductionChart() {

        dailyProductionChart.getData().clear();

        if (dailyProductionSolarPanelSelector.getValue() == null ||
                dailyProductionDatePicker.getValue() == null) {
            return;
        }

        String selectedPanel = dailyProductionSolarPanelSelector.getValue();

        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        SolarSite selectedSite = null;

        // Henter det valgte solcelleanlæg, hvis brugeren har valgt ét anlæg.
        if (!selectedPanel.equals("Alle solpaneler")) {

            int siteId = Integer.parseInt(selectedPanel);

            selectedSite = solarSiteManager.getSiteById(siteId);

            if (selectedSite == null) {
                return;
            }
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Produktion");

        for (int hour = 0; hour < 24; hour++) {

            double production;

            // Beregner produktionen for alle solpaneler.
            if (selectedPanel.equals("Alle solpaneler")) {

                production = solarSiteManager.calculateAllHourlyProduction(
                        selectedDate, hour);

            } else {

                // Det valgte anlæg beregner sin egen produktion.
                production = selectedSite.calculateHourlyProduction(
                        selectedDate, hour);
            }

            // Opretter et interval på én time.
            String interval = String.format(
                    "%02d-%02d", hour, hour + 1);

            series.getData().add(
                    new XYChart.Data<>(interval, production));
        }

        dailyProductionChart.getData().add(series);
    }

    @FXML
    protected void onShowMonthlyProductionClick() {
        updateMonthlyProductionChart();
    }

    /**
     * Updates the monthly production chart.
     */
    @FXML
    protected void updateMonthlyProductionChart() {

        monthlyProductionChart.getData().clear();

        if (monthSelector.getValue() == null ||
                yearSelector.getValue() == null) {
            return;
        }

        // Henter den valgte måned og årstal.
        int month = monthSelector.getSelectionModel().getSelectedIndex() + 1;
        int year = Integer.parseInt(yearSelector.getValue());

        YearMonth selectedMonth = YearMonth.of(year, month);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Samlet produktion (kWh)");

        // Hvert solcelleanlæg beregner sin egen månedlige produktion.
        for (SolarSite site : solarSiteManager.getSolarSites()) {

            double production = site.calculateMonthlyProduction(selectedMonth);

            series.getData().add(
                    new XYChart.Data<>(
                            String.valueOf(site.getSiteId()), production));
        }

        monthlyProductionChart.getData().add(series);
    }
}
