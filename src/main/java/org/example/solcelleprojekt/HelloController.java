package org.example.solcelleprojekt;


import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

public class HelloController {

    /*
    Indeholder alle registreringer fra CSV-filen.
    Har rykket den uden for initialize så den kan
    tilgås af alle metoder i controlleren
     */
    ArrayList<SolarData> data = new ArrayList<>();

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

    /**
     * Everything in here will be initialized directly on program start.
     */
    @FXML
    public void initialize() throws FileNotFoundException {
        initializeSelectors();
        dailyProductionDatePicker.setValue(LocalDate.now());
        // Opretter et objekt til indlæsning af CSV-filen.
        SolarDataReader solarDataReader = new SolarDataReader();

        // Indlæser alle registreringer fra CSV-filen og gemmer dem i vores ArrayList.
        // Filen indlæses kun en gang ved programmets opstart.
        data.addAll(solarDataReader.readData("data/solcelle1.csv"));


        // Sætter startdatoen til den første dato i datasættet.

        dailyProductionDatePicker.setValue(LocalDate.of(2016, 8, 15));


    }
    //TODO Hent S ID fra filen, og lav dette til valgmuligeder istedet

    @FXML
    private void initializeSelectors() {
        dailyProductionSolarPanelSelector.getItems().addAll("Panel 1", "Panel 2");
        dailyProductionSolarPanelSelector.setValue("Panel 1");
        monthSelector.getItems().addAll("Januar", "Februar", "Marts", "April", "Maj", "Juni", "Juli", "August", "September", "October", "November", "December");
        yearSelector.getItems().addAll("2020", "2021", "2022", "2023", "2024", "2025");



    }

    /**
     * Kaldes når brugeren vælger en dato i DatePicker.
     * læser de indlæste solcelledata og finderregistreringer der matcher den valgte dato.
     * Resultaterne udskrives lige pt i konsollen for at teste om filtreringen funger korrekt.
     */
    @FXML
    protected void dailyProductionDateChosen(){
       // dateSelector.setFilteredDate(dailyProductionDatePicker.getValue());

        //Henter vaglte dato fra datePicker
        LocalDate selectedDate = dailyProductionDatePicker.getValue();

        //stopper metode hvis bruger ikke vægler dato
        if (selectedDate==null){
            return;
        }
    //gemmer valgt dato i dateSelector
        dateSelector.setFilteredDate(selectedDate);

        System.out.println("Valgt dato:"+selectedDate);

        //tæller registreinger der tilhøre givet dato
        int count=0;

        //gennemgår registrringer i arraylist
        for (SolarData solarData : data) {

            //sammenligner registrerings dato med brugers valgte dato - kun matchende registreringer kommer med
            if (solarData.getSolCelleDate().equals(selectedDate)){

                // skriver ud i konsol til test indtil vi har java fx der kan tage imod data'en
                //TODO skal fjernes senere
                System.out.println("Solcelle id:"+solarData.getscID());
                System.out.println("Tidspunkt:"+solarData.getSolCelleTime());
                System.out.println("Produktion:"+solarData.getOnline());

                // øgere tælleren for hver registrering der matcher dato
                count ++;
            }
        }
        System.out.println("Antal registreringer for valgte dato:"+count);
    }


}

