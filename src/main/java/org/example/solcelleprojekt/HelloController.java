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
 * Controls the user interface and handles user selections.
 *
 * The class connects the JavaFX user interface with the program's data
 * and is responsible for loading solar panel data and initializing
 * the available options in the user interface.
 */
public class HelloController {

    private SolarSiteManager solarSiteManager = new SolarSiteManager();
    private EnergyCalculator energyCalculator = new EnergyCalculator();
    ArrayList<SolarData> data = new ArrayList<>();

    @FXML
    private BarChart<String, Number> dailyProductionChart;

    @FXML
    private BarChart<String, Number> monthlyProductionChart;

    /*
    Indeholder alle registreringer fra CSV-filen.
    Placeret uden for initialize, så listen kan
    tilgås af alle metoder i controlleren.
     */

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
        data.addAll(solarDataReader.readData("Data/solcelle1.csv"));

        // Fordeler registreringerne på de forskellige solcelleanlæg.
        solarSiteManager.createSites(data);

        // Udfylder valgmulighederne i brugerfladen.
        initializeSelectors();

        // Sætter startdatoen til den første dato i datasættet.
        dailyProductionDatePicker.setValue(LocalDate.of(2023, 7, 11));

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


    private void updateSolarPanelSelector() {

        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        // Fjerner de tidligere valgmuligheder.
        dailyProductionSolarPanelSelector.getItems().clear();

        // Tilføjer muligheden for at vælge alle solpaneler.
        dailyProductionSolarPanelSelector.getItems().add("Alle solpaneler");

        // Gennemgår alle registreringer.
        for (SolarData solarData : data) {

            // Kontrollerer om registreringen matcher den valgte dato.
            if (solarData.getSolCelleDate().equals(selectedDate)) {

                String siteId = String.valueOf(solarData.getscID());

                // Undgår at tilføje samme solpanel flere gange.
                if (!dailyProductionSolarPanelSelector.getItems().contains(siteId)) {

                    dailyProductionSolarPanelSelector.getItems().add(siteId);
                }
            }
        }

        // Vælger alle solpaneler som standard.
        dailyProductionSolarPanelSelector.getSelectionModel().selectFirst();
    }


    /**
     * Take data from data
     * Make an sort of date by if
     *  if(data is from data setFilteredDate)
     *      {Add to barchart}
     *  else
     *      Continue
     */


    /**
     * Initializes the choice boxes in the user interface.
     *
     * Retrieves the solar panel IDs from SolarSiteManager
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

        // Henter alle årstal fra datasættet.
        for (SolarData solarData : data) {

            String year = String.valueOf(
                    solarData.getSolCelleDate().getYear());

            // Undgår at tilføje samme årstal flere gange.
            if (!yearSelector.getItems().contains(year)) {
                yearSelector.getItems().add(year);
            }
        }

        // Sorterer årstallene i stigende rækkefølge.
        yearSelector.getItems().sort(String::compareTo);

        // Vælger standardværdier.
        monthSelector.setValue("Juli");
        yearSelector.getSelectionModel().selectFirst();
    }

    /**
     * Kaldes når brugeren vælger en dato i DatePicker.
     * Gennemgår de indlæste solcelledata og finder
     * registreringer, der matcher den valgte dato.
     * <p>
     * Resultaterne udskrives midlertidigt i konsollen
     * for at teste, om filtreringen fungerer korrekt.
     *
     * @return
     */
    @FXML
    protected LocalDate dailyProductionDateChosen() {
        return dailyProductionDatePicker.getValue();
    }

    @FXML
    protected void onShowButtonClick(){
        updateDailyProductionChart();
    }

    @FXML
    protected void updateDailyProductionChart() {
        dailyProductionChart.getData().clear();

        if (dailyProductionSolarPanelSelector.getValue() == null ||
                dailyProductionDatePicker.getValue() == null) {
            return;
        }

        String selectedPanel = dailyProductionSolarPanelSelector.getValue();

        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Produktion");

        for (int hour = 0; hour < 24; hour++) {

            double production;

            // Beregner produktionen for alle solpaneler.
            if (selectedPanel.equals("Alle solpaneler")) {

                production = energyCalculator.calculateAllHourlyProduction(
                        data, selectedDate, hour);

            } else {

                // Beregner produktionen for det valgte solpanel.
                int siteId = Integer.parseInt(selectedPanel);

                production = energyCalculator.calculateHourlyProduction(
                        data, siteId, selectedDate, hour);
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
    protected void onShowMonthlyProductionClick(){
        updateMonthlyProductionChart();
    }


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

        // Beregner produktionen for hvert solcelleanlæg.
        for (SolarSite site : solarSiteManager.getSolarSites()) {

            double production = energyCalculator.calculateMonthlyProduction(
                    data, site.getSiteId(), selectedMonth);

            series.getData().add(
                    new XYChart.Data<>(
                            String.valueOf(site.getSiteId()), production));
        }

        monthlyProductionChart.getData().add(series);
    }
}