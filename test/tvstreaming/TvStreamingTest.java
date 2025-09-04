package tvstreaming;

import java.io.ByteArrayInputStream;
import java.util.Scanner;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class TvStreamingTest {

    @BeforeEach
    void setUp() {
        // Clear series list and add sample series before each test
        TvStreaming.seriesList.clear();
        TvStreaming.seriesList.add(new TvStreaming.Series(101, "Test Series A", 12, 10));
        TvStreaming.seriesList.add(new TvStreaming.Series(102, "Test Series B", 15, 20));
    }

    @AfterEach
    void tearDown() {
        // Clear series list after each test
        TvStreaming.seriesList.clear();
    }

    @Test
    void TestSearchSeries() {
        String simulatedInput = "101\n"; // Existing series
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.searchSeries(input);

        // Verify series exists
        TvStreaming.Series found = null;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 101) {
                found = s;
                break;
            }
        }
        assertNotNull(found);
        assertEquals("Test Series A", found.seriesName);
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        String simulatedInput = "999\n"; 
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.searchSeries(input);

        // Verify series does not exist
        TvStreaming.Series found = null;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 999) {
                found = s;
                break;
            }
        }
        assertNull(found);
    }

    @Test
    void TestUpdateSeries() {
        String simulatedInput = "101\n16\n"; 
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.ageSeries(input);

        TvStreaming.Series updated = null;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 101) {
                updated = s;
                break;
            }
        }

        assertNotNull(updated);
        assertEquals(16, updated.ageRestriction);
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        String simulatedInput = "102\n18\n"; 
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.ageSeries(input);

        TvStreaming.Series updated = null;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 102) {
                updated = s;
                break;
            }
        }

        assertNotNull(updated);
        assertEquals(18, updated.ageRestriction);
    }

    @Test
    void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        
        // First invalid input 25, then valid 17
        String simulatedInput = "102\n25\n17\n";
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.ageSeries(input);

        TvStreaming.Series updated = null;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 102) {
                updated = s;
                break;
            }
        }

        assertNotNull(updated);
        assertEquals(17, updated.ageRestriction); 
    }

    @Test
    void TestDeleteSeries() {
        String simulatedInput = "101\ny\n"; 
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.delSeries(input);

        // Verify deletion
        boolean exists = false;
        for (TvStreaming.Series s : TvStreaming.seriesList) {
            if (s.seriesId == 101) exists = true;
        }
        assertFalse(exists);
        assertEquals(1, TvStreaming.seriesList.size());
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        String simulatedInput = "999\n"; 
        Scanner input = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes()));
        TvStreaming.delSeries(input);

        // Verify no deletion occurred
        assertEquals(2, TvStreaming.seriesList.size());
    }
}
