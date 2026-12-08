package org.example.solcelleprojekt;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles the loading of solar panel data from a CSV file.
 *
 * Each measurement is converted into a {@link SolarData}
 * object that can be used by the rest of the program.
 */
public class SolarDataReader {

    /**
     * Reads the data file and creates a list of solar panel measurements.
     * The header and empty lines are skipped.
     *
     * @param fileName the path to the CSV file
     * @return a list of measurements from the file
     * @throws FileNotFoundException if the file cannot be found
     * @throws NumberFormatException if an ID or production value is invalid
     * @throws java.time.format.DateTimeParseException if a timestamp is invalid
     * @throws ArrayIndexOutOfBoundsException if a row is missing required columns
     */
    public ArrayList<SolarData> readData(String fileName)
            throws FileNotFoundException {

        ArrayList<SolarData> solarData = new ArrayList<>();

        File file = new File(fileName);

        System.out.println("filplacering: " + file.getAbsolutePath());
        System.out.println("filstørelse:" + file.length() + "bytes");

        try (Scanner input = new Scanner(new File(fileName))) {

            // Skips the column headers
            if (input.hasNextLine()) {
                input.nextLine();
            }

            while (input.hasNextLine()) {

                String line = input.nextLine();

                // Skips empty lines
                if (line.isBlank()) {
                    continue;
                }

                // Splits the row and keeps empty columns
                String[] data = line.split(",", -1);

                // Extracts the required values from the row
                LocalDateTime dateTime =
                        LocalDateTime.parse(data[1].replace(" ", ""));

                int solCelleID = Integer.parseInt(data[2]);
                double online = Double.parseDouble(data[4]);

                // Creates a SolarData object from the measurement
                SolarData value = new SolarData(
                        solCelleID,
                        dateTime.toLocalDate(),
                        dateTime.toLocalTime(),
                        online);

                solarData.add(value);
            }
        }

        return solarData;
    }
}