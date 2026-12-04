package org.example.solcelleprojekt;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class SolarDataReader {

    /*
    læser solcelle data
    filename - placering af data
     */
    public ArrayList<SolarData> readData(String fileName)
            throws FileNotFoundException {
        ArrayList<SolarData> solarData = new ArrayList<>();

        File file = new File(fileName);

        System.out.println("filplacering: " + file.getAbsolutePath());
        System.out.println("filstørelse:" + file.length()+"bytes");

        try (Scanner input = new Scanner(new File(fileName))) {
            //springer kollonne overskrifterne over
            if (input.hasNextLine()) {
                input.nextLine();
            }
            // læs alle rækker i fil
            while (input.hasNextLine()) {
                String line = input.nextLine();

                if (line.isBlank()) {
                    continue;
                }
                // t adskiller kollonerne og -1 bevare tomme kollonner i slutning af linje
                String[] data = line.split(",", -1);
            //hent værdier fra kolonner
                LocalDateTime dateTime = LocalDateTime.parse(data[1]);
                int solCelleID = Integer.parseInt(data[2]);
                double online = Double.parseDouble(data[4]);

                SolarData value = new SolarData(solCelleID,
                        dateTime.toLocalDate(),
                        dateTime.toLocalTime(),
                        online);
                solarData.add(value);
            }

        }
        return solarData;
    }

}