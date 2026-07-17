package com.scraper.service;

import com.scraper.exception.ScraperException;
import com.scraper.model.QuoteItem;
import com.scraper.model.ScrapedItem;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExportServiceTest {

    private ExportService exportService;
    private List<ScrapedItem> items;
    private File csvFile;
    private File txtFile;

    @BeforeEach
    void setUp() {
        exportService = new ExportService();
        items = new ArrayList<>();
        items.add(new QuoteItem("Test Quote", "Test Author", Arrays.asList("test", "quote")));
        
        csvFile = new File("data/scraped_data.csv");
        txtFile = new File("data/scraped_data.txt");
    }

    @AfterEach
    void tearDown() {
        if (csvFile.exists()) csvFile.delete();
        if (txtFile.exists()) txtFile.delete();
    }

    @Test
    void testExportToCsvSuccess() {
        assertDoesNotThrow(() -> exportService.exportToCsv(items));
        assertTrue(csvFile.exists(), "CSV file should be created");
        assertTrue(csvFile.length() > 0, "CSV file should not be empty");
    }

    @Test
    void testExportToTxtSuccess() {
        assertDoesNotThrow(() -> exportService.exportToTxt(items));
        assertTrue(txtFile.exists(), "TXT file should be created");
        assertTrue(txtFile.length() > 0, "TXT file should not be empty");
    }

    @Test
    void testExportEmptyListThrowsException() {
        ScraperException exception = assertThrows(ScraperException.class, 
            () -> exportService.exportToCsv(new ArrayList<>()));
        assertEquals("No data available to export.", exception.getMessage());
    }
}
