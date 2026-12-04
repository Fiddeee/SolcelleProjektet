package org.example.solcelleprojekt;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles the loading of solar panel data from the data file
 *
 * The class converts the raw data from the file into SolarData objects,
 * allowing the rest of the program to work with the measurements
 * and use them to filter and calculate energy production
 */
public class SolarDataReader {

    // Reads solar panel data from a file and makes it available to the rest of the program
    // fileName specifies the location of the data file to be loaded
    public ArrayList<SolarData> readData(String fileName)
            throws FileNotFoundException {
        ArrayList<SolarData> solarData = new ArrayList<>();

        File file = new File(fileName);

        System.out.println("filplacering: " + file.getAbsolutePath());
        System.out.println("filstørelse:" + file.length()+"bytes");

        try (Scanner input = new Scanner(new File(fileName))) {
            // Skips the column headers because they do not contain measurements
            if (input.hasNextLine()) {
                input.nextLine();
            }
            // Reads the file line by line
            while (input.hasNextLine()) {
                String line = input.nextLine();

                // Skips empty lines to prevent problems during data loading
                if (line.isBlank()) {
                    continue;
                }
                // Separates the columns, and -1 preserves empty columns at the end of a line
                String[] data = line.split(",", -1);

                // Extracts the values from the dataset needed to create a SolarData object
                // The timestamp is split into a date and a time for use when filtering the data
                LocalDateTime dateTime = LocalDateTime.parse(data[1].replace(" ", ""));
                int solCelleID = Integer.parseInt(data[2]);
                double online = Double.parseDouble(data[4]);

                // Combines the information from the row into an object the rest of the program can use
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