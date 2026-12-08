
package org.example.solcelleprojekt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class SolarSiteManagerTest {

    private SolarSiteManager manager;

    private final LocalDate date =
            LocalDate.of(2015, 6, 16);

    @BeforeEach
    void setUp() {

        manager = new SolarSiteManager();

        ArrayList<SolarData> data = new ArrayList<>();

        data.add(new SolarData(
                16011, date,
                LocalTime.of(12, 0), 2000));

        data.add(new SolarData(
                16011, date,
                LocalTime.of(13, 0), 3000));

        data.add(new SolarData(
                16012, date,
                LocalTime.of(12, 0), 4000));

        data.add(new SolarData(
                16012, date,
                LocalTime.of(13, 0), 5000));

        data.add(new SolarData(
                16013, date.plusDays(1),
                LocalTime.of(12, 0), 6000));

        manager.createSites(data);
    }

    @Test
    void testCreateSites() {

        assertEquals(3, manager.getSolarSites().size());

        assertEquals(
                2, manager.getSiteById(16011).getReadings().size());
    }

    @Test
    void testGetSiteById() {

        SolarSite site = manager.getSiteById(16011);

        assertNotNull(site);
        assertEquals(16011, site.getSiteId());
    }

    @Test
    void testGetSiteByInvalidId() {

        assertNull(manager.getSiteById(99999));
    }

    @Test
    void testGetSolarSites() {

        assertEquals(3, manager.getSolarSites().size());
    }

    @Test
    void testGetSitesByDate() {

        var sites = manager.getSitesByDate(date);

        assertEquals(2, sites.size());

        for (SolarSite site : sites) {

            assertTrue(site.hasReadingsOnDate(date));
        }
    }

    @Test
    void testGetSitesByDateWithoutReadings() {

        assertTrue(
                manager.getSitesByDate(date.minusDays(1))
                        .isEmpty());
    }

    @Test
    void testCalculateAllHourlyProduction() {

        double result =
                manager.calculateAllHourlyProduction(date, 12);

        assertEquals(6.0, result, 0.001);
    }

    @Test
    void testCalculateAllDailyProduction() {

        double result =
                manager.calculateAllDailyProduction(date);

        assertEquals(14.0, result, 0.001);
    }

    @Test
    void testCalculateAllMonthlyProduction() {

        double result =
                manager.calculateAllMonthlyProduction(
                        YearMonth.of(2015, 6));

        assertEquals(20.0, result, 0.001);
    }

    @Test
    void testGetEarliestDate() {

        assertEquals(date, manager.getEarliestDate());
    }

    @Test
    void testEmptyManager() {

        SolarSiteManager emptyManager =
                new SolarSiteManager();

        assertTrue(emptyManager.getSolarSites().isEmpty());

        assertNull(emptyManager.getEarliestDate());

        assertEquals(
                0.0,
                emptyManager.calculateAllDailyProduction(date),
                0.001);
    }

    @Test
    void testGetSolarSitesReturnsCopy() {

        var sites = manager.getSolarSites();

        sites.clear();

        assertEquals(3, manager.getSolarSites().size());
    }

    @Test
    void testCreateSitesClearsPreviousData() {

        ArrayList<SolarData> newData = new ArrayList<>();

        newData.add(new SolarData(
                16020, date,
                LocalTime.of(12, 0), 2000));

        manager.createSites(newData);

        assertEquals(1, manager.getSolarSites().size());

        assertNull(manager.getSiteById(16011));

        assertNotNull(manager.getSiteById(16020));
    }

    @Test
    void testCalculateProductionWithoutReadings() {

        LocalDate invalidDate = date.minusDays(1);

        assertEquals(
                0.0,
                manager.calculateAllHourlyProduction(
                        invalidDate, 12),
                0.001);

        assertEquals(
                0.0,
                manager.calculateAllDailyProduction(invalidDate),
                0.001);

        assertEquals(
                0.0,
                manager.calculateAllMonthlyProduction(
                        YearMonth.of(2014, 1)),
                0.001);
    }
}
