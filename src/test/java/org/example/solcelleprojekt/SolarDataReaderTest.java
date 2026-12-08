
package org.example.solcelleprojekt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class SolarDataReaderTest {

    private SolarDataReader reader;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {

        reader = new SolarDataReader();
    }

    @Test
    void testReadData() throws IOException {

        Path file = tempDir.resolve("testdata.csv");

        Files.writeString(file,
                "ID,DateTime,SiteID,Offline,Online\n" +
                        "1,2015-06-16T12:00:00,16011,0,2000\n" +
                        "2,2015-06-16T13:00:00,16012,0,3000\n");

        ArrayList<SolarData> result =
                reader.readData(file.toString());

        assertEquals(2, result.size());

        SolarData firstReading = result.get(0);

        assertEquals(16011, firstReading.getscID());

        assertEquals(
                LocalDate.of(2015, 6, 16),
                firstReading.getSolCelleDate());

        assertEquals(
                LocalTime.of(12, 0),
                firstReading.getSolCelleTime());

        assertEquals(
                2000.0, firstReading.getOnline(), 0.001);

        assertEquals(16012, result.get(1).getscID());

        assertEquals(
                3000.0, result.get(1).getOnline(), 0.001);
    }

    @Test
    void testReadEmptyFile() throws IOException {

        Path file = tempDir.resolve("empty.csv");

        Files.writeString(file, "");

        ArrayList<SolarData> result =
                reader.readData(file.toString());

        assertTrue(result.isEmpty());
    }

    @Test
    void testReadFileWithOnlyHeader() throws IOException {

        Path file = tempDir.resolve("header.csv");

        Files.writeString(file,
                "ID,DateTime,SiteID,Offline,Online\n");

        ArrayList<SolarData> result =
                reader.readData(file.toString());

        assertTrue(result.isEmpty());
    }

    @Test
    void testReadFileWithEmptyLines() throws IOException {

        Path file = tempDir.resolve("emptylines.csv");

        Files.writeString(file,
                "ID,DateTime,SiteID,Offline,Online\n" +
                        "\n" +
                        "1,2015-06-16T12:00:00,16011,0,2000\n" +
                        "\n");

        ArrayList<SolarData> result =
                reader.readData(file.toString());

        assertEquals(1, result.size());
    }

    @Test
    void testReadFileNotFound() {

        Path file = tempDir.resolve("missing.csv");

        assertThrows(
                FileNotFoundException.class,
                () -> reader.readData(file.toString()));
    }

    @Test
    void testReadInvalidProductionValue() throws IOException {

        Path file = tempDir.resolve("invalid.csv");

        Files.writeString(file,
                "ID,DateTime,SiteID,Offline,Online\n" +
                        "1,2015-06-16T12:00:00,16011,0,INVALID\n");

        assertThrows(
                NumberFormatException.class,
                () -> reader.readData(file.toString()));
    }
}
