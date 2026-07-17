package com.scraper.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.ScrapedItem;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QuoteScraperTest {

    @Test
    void testScrapeValid() {
        QuoteScraper scraper = new QuoteScraper();
        try {
            List<ScrapedItem> items = scraper.scrape();
            assertNotNull(items);
            assertFalse(items.isEmpty(), "Scraper should return at least one quote");
            
            ScrapedItem firstItem = items.get(0);
            assertNotNull(firstItem.getRowValues()[1], "Text should not be null");
            assertNotNull(firstItem.getRowValues()[2], "Author should not be null");
            
        } catch (ScraperException e) {
            fail("Exception should not be thrown for a valid URL: " + e.getMessage());
        }
    }
}
