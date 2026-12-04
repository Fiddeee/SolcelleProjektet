package org.example.solcelleprojekt;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import javafx.application.Application;


public class Launcher {
    public static void main(String[] args) throws FileNotFoundException {
        Application.launch(HelloApplication.class, args);


        SolarDataReader solarDataReader = new SolarDataReader();

        ArrayList<SolarData> data = new ArrayList<>();

        data.addAll(solarDataReader.readData("Data/solcelle1.csv"));

        System.out.println("Antal registreringer: " + data.size());


        for (int i = 0; i < Math.min(30, data.size()); i++) {
            SolarData solarData = data.get(i);
            System.out.println("registrering: " + (i + 1));
            System.out.println("solcelleID: " + solarData.getscID());
            System.out.println("dato: " + solarData.getSolCelleDate());
            System.out.println("tidspunkt: " + solarData.getSolCelleTime());
            System.out.println("produktion: " + solarData.getOnline() + "kWh");
        }

    }
}





