package tvstreamingapp;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import tvstreamingapp.PremiumSeries;
import tvstreamingapp.Series;
import tvstreamingapp.SeriesModel;

public class SeriesTest {

    private Series seriesManager;

    @Before
    public void setUp() {
        seriesManager = new Series();
        seriesManager.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        seriesManager.getSeriesList().add(new SeriesModel("102", "Bargain Hunters", "10", "15"));
        seriesManager.getSeriesList().add(new PremiumSeries("201", "Future Tech", "16", "8", true));
    }

    @Test
    public void testSearchSeries_WhenSeriesIsFound() {
        String correctId = "101";
        SeriesModel foundSeries = seriesManager.findSeriesById(correctId);
        assertNotNull(foundSeries);
        assertEquals("Extreme Sports", foundSeries.getSeriesName());
    }

    @Test
    public void testSearchSeries_SeriesNotFound() {
        String incorrectId = "999";
        SeriesModel foundSeries = seriesManager.findSeriesById(incorrectId);
        assertNull(foundSeries);
    }

    @Test
    public void testUpdateSeries() {
        String idToUpdate = "101";
        String newName = "Extreme Sports 2025";
        String newAge = "16";
        String newEpisodes = "12";

        boolean updated = seriesManager.updateSeriesDetails(idToUpdate, newName, newAge, newEpisodes);
        SeriesModel updatedSeries = (SeriesModel) seriesManager.findSeriesById(idToUpdate);

        assertTrue(updated);
        assertEquals(newName, updatedSeries.getSeriesName());
        assertEquals(newAge, updatedSeries.getSeriesAge());
        assertEquals(newEpisodes, updatedSeries.getSeriesNumberOfEpisodes());
    }

    @Test
    public void testDeleteSeries() {
        int initialSize = seriesManager.getSeriesList().size();
        String idToDelete = "101";

        boolean deleted = seriesManager.deleteSeriesById(idToDelete);

        assertTrue(deleted);
        assertEquals(initialSize - 1, seriesManager.getSeriesList().size());
        assertNull(seriesManager.findSeriesById(idToDelete));
    }

    @Test
    public void testDeleteSeries_SeriesNotFound() {
        int initialSize = seriesManager.getSeriesList().size();
        String incorrectId = "999";

        boolean deleted = seriesManager.deleteSeriesById(incorrectId);

        assertFalse(deleted);
        assertEquals(initialSize, seriesManager.getSeriesList().size());
    }

    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesManager.isValidAge("12"));
        assertTrue(seriesManager.isValidAge("16"));
        assertTrue(seriesManager.isValidAge("18"));
    }

    @Test
    public void testSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(seriesManager.isValidAge("1"));
        assertFalse(seriesManager.isValidAge("19"));
        assertFalse(seriesManager.isValidAge("17"));
        assertFalse(seriesManager.isValidAge("14"));
        assertFalse(seriesManager.isValidAge("10"));
    }
}