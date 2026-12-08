
package org.example.solcelleprojekt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.*;

class SolarSiteTest {

    private SolarSite site;

    private final LocalDate date =
            LocalDate.of(2015, 6, 16);

    @BeforeEach
    void setUp() {

        site = new SolarSite(16011);

        site.addReading(new SolarData(
                16011, date,
                LocalTime.of(12, 0), 2000));

        site.addReading(new SolarData(
                16011, date,
                LocalTime.of(12, 30), 3000));

        site.addReading(new SolarData(
                16011, date,
                LocalTime.of(13, 0), 4000));

        site.addReading(new SolarData(
                16011, date.plusDays(1),
                LocalTime.of(12, 0), 6000));

        site.addReading(new SolarData(
                16011, date.plusMonths(1),
                LocalTime.of(12, 0), 8000));
    }

    @Test
    void testGetSiteId() {

        assertEquals(16011, site.getSiteId());
    }

    @Test
    void testAddReading() {

        SolarData reading = new SolarData(
                16011, date,
                LocalTime.of(14, 0), 1000);

        site.addReading(reading);

        assertEquals(6, site.getReadings().size());
        assertTrue(site.getReadings().contains(reading));
    }

    @Test
    void testGetReadings() {

        assertEquals(5, site.getReadings().size());
    }

    @Test
    void testFilterDates() {

        assertEquals(3, site.filterDates(date).size());

        for (SolarData reading : site.filterDates(date)) {

            assertEquals(date, reading.getSolCelleDate());
        }
    }

    @Test
    void testFilterDatesWithoutReadings() {

        assertTrue(
                site.filterDates(date.minusDays(1)).isEmpty());
    }

    @Test
    void testCalculateHourlyProduction() {

        double result =
                site.calculateHourlyProduction(date, 12);

        assertEquals(5.0, result, 0.001);
    }

    @Test
    void testCalculateHourlyProductionWithoutReadings() {

        double result =
                site.calculateHourlyProduction(date, 8);

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testCalculateDailyProduction() {

        double result =
                site.calculateDailyProduction(date);

        assertEquals(9.0, result, 0.001);
    }

    @Test
    void testCalculateDailyProductionWithoutReadings() {

        double result = site.calculateDailyProduction(
                date.minusDays(1));

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testCalculateMonthlyProduction() {

        double result = site.calculateMonthlyProduction(
                YearMonth.of(2015, 6));

        assertEquals(15.0, result, 0.001);
    }

    @Test
    void testCalculateMonthlyProductionWithoutReadings() {

        double result = site.calculateMonthlyProduction(
                YearMonth.of(2015, 1));

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testHasReadingsOnDate() {

        assertTrue(site.hasReadingsOnDate(date));
    }

    @Test
    void testHasNoReadingsOnDate() {

        assertFalse(
                site.hasReadingsOnDate(date.minusDays(1)));
    }

    @Test
    void testAddReadingWithWrongSiteId() {

        SolarData invalidReading = new SolarData(
                99999, date,
                LocalTime.of(12, 0), 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> site.addReading(invalidReading));

        assertEquals(5, site.getReadings().size());
    }

    @Test
    void testGetReadingsReturnsCopy() {

        var readings = site.getReadings();

        readings.clear();

        assertEquals(5, site.getReadings().size());
    }
}
