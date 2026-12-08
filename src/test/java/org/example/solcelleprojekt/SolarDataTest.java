
package org.example.solcelleprojekt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class SolarDataTest {

    private SolarData solarData;

    @BeforeEach
    void setUp() {

        solarData = new SolarData(
                16011,
                LocalDate.of(2015, 6, 16),
                LocalTime.of(12, 0),
                2500.0);
    }

    @Test
    void testGetScID() {

        assertEquals(16011, solarData.getscID());
    }

    @Test
    void testGetSolCelleDate() {

        assertEquals(
                LocalDate.of(2015, 6, 16),
                solarData.getSolCelleDate());
    }

    @Test
    void testGetSolCelleTime() {

        assertEquals(
                LocalTime.of(12, 0),
                solarData.getSolCelleTime());
    }

    @Test
    void testGetOnline() {

        assertEquals(2500.0, solarData.getOnline(), 0.001);
    }
}
