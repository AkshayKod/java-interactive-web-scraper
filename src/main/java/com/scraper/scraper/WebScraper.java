package com.scraper.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.ScrapedItem;

import java.util.List;

/**
 * Interface defining the contract for all web scrapers.
 */
public interface WebScraper {
    
    /**
     * Scrapes a target website and returns a list of scraped items.
     *
     * @return a list of ScrapedItem objects
     * @throws ScraperException if an error occurs during scraping (e.g., network error, parsing error)
     */
    List<ScrapedItem> scrape() throws ScraperException;
    
    /**
     * Returns the name or source URL of the scraper.
     * @return name of the scraper
     */
    String getSourceName();
}
