package com.scraper.service;

import com.scraper.exception.ScraperException;
import com.scraper.model.ScrapedItem;
import com.scraper.util.FileUtil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportService {

    private static final String CSV_FILE_PATH = "data/scraped_data.csv";
    private static final String TXT_FILE_PATH = "data/scraped_data.txt";

    public void exportToCsv(List<ScrapedItem> items) throws ScraperException {
        if (items == null || items.isEmpty()) {
            throw new ScraperException("No data available to export.");
        }

        FileUtil.ensureDataDirectoryExists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE_PATH))) {
            // Write headers
            String[] headers = items.get(0).getHeaders();
            writer.write(String.join(",", headers));
            writer.newLine();

            // Write rows
            for (ScrapedItem item : items) {
                writer.write(item.toCsv());
                writer.newLine();
            }
            System.out.println("Data successfully exported to " + CSV_FILE_PATH);
        } catch (IOException e) {
            throw new ScraperException("Failed to export data to CSV.", e);
        }
    }

    public void exportToTxt(List<ScrapedItem> items) throws ScraperException {
        if (items == null || items.isEmpty()) {
            throw new ScraperException("No data available to export.");
        }

        FileUtil.ensureDataDirectoryExists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TXT_FILE_PATH))) {
            for (ScrapedItem item : items) {
                writer.write(item.toString());
                writer.newLine();
            }
            System.out.println("Data successfully exported to " + TXT_FILE_PATH);
        } catch (IOException e) {
            throw new ScraperException("Failed to export data to TXT.", e);
        }
    }
}
