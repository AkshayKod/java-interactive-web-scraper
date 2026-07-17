package com.scraper.service;

import com.scraper.model.QuoteItem;
import com.scraper.model.ScrapedItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchServiceTest {

    private SearchService searchService;
    private List<ScrapedItem> items;

    @BeforeEach
    void setUp() {
        searchService = new SearchService();
        items = new ArrayList<>();
        items.add(new QuoteItem("The only way to do great work is to love what you do.", "Steve Jobs", Arrays.asList("work", "passion")));
        items.add(new QuoteItem("I have not failed. I've just found 10,000 ways that won't work.", "Thomas A. Edison", Arrays.asList("failure", "persistence")));
    }

    @Test
    void testSearchMatchAuthor() {
        List<ScrapedItem> results = searchService.search(items, "Edison");
        assertEquals(1, results.size());
        assertTrue(results.get(0).matches("Edison"));
    }

    @Test
    void testSearchMatchText() {
        List<ScrapedItem> results = searchService.search(items, "great work");
        assertEquals(1, results.size());
        assertTrue(results.get(0).matches("great work"));
    }

    @Test
    void testSearchNoMatch() {
        List<ScrapedItem> results = searchService.search(items, "Einstein");
        assertTrue(results.isEmpty());
    }
    
    @Test
    void testSearchEmptyKeyword() {
        List<ScrapedItem> results = searchService.search(items, "");
        assertEquals(2, results.size(), "Empty keyword should return all items");
    }
}
