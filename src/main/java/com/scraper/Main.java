package com.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.ScrapedItem;
import com.scraper.scraper.BookScraper;
import com.scraper.scraper.HackerNewsScraper;
import com.scraper.scraper.QuoteScraper;
import com.scraper.scraper.WebScraper;
import com.scraper.service.ExportService;
import com.scraper.service.SearchService;
import com.scraper.util.TablePrinter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<ScrapedItem> currentResults = new ArrayList<>();
    private static String currentSource = "None";
    private static String lastScrapeTime = "Never";
    
    private static final ExportService exportService = new ExportService();
    private static final SearchService searchService = new SearchService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        
        while (!exit) {
            printMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    performScraping(new HackerNewsScraper());
                    break;
                case 2:
                    // Using BookScraper as a placeholder for product information
                    performScraping(new BookScraper());
                    break;
                case 3:
                    performScraping(new QuoteScraper());
                    break;
                case 4:
                    performScraping(new BookScraper());
                    break;
                case 5:
                    saveToCsv();
                    break;
                case 6:
                    saveToTxt();
                    break;
                case 7:
                    searchData();
                    break;
                case 8:
                    clearData();
                    break;
                case 9:
                    exit = true;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=====================================");
        System.out.println("      INTERACTIVE WEB SCRAPER");
        System.out.println("=====================================");
        System.out.println("1. Scrape News Headlines");
        System.out.println("2. Scrape Product Information");
        System.out.println("3. Scrape Quotes");
        System.out.println("4. Scrape Book Information");
        System.out.println("5. Save Results to CSV");
        System.out.println("6. Save Results to TXT");
        System.out.println("7. Search Results");
        System.out.println("8. Clear Results");
        System.out.println("9. Exit");
        System.out.println("-------------------------------------");
        System.out.println("Current Source: " + currentSource);
        System.out.println("Total Records: " + currentResults.size());
        System.out.println("Last Scraped: " + lastScrapeTime);
        System.out.println("=====================================");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return choice;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // consume bad input
            return -1;
        }
    }

    private static void performScraping(WebScraper scraper) {
        System.out.println("\nScraping data from " + scraper.getSourceName() + "...");
        try {
            List<ScrapedItem> results = scraper.scrape();
            if (results != null && !results.isEmpty()) {
                currentResults = results;
                currentSource = scraper.getSourceName();
                lastScrapeTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                System.out.println("Successfully scraped " + results.size() + " items.");
                TablePrinter.printTable(currentResults);
            } else {
                System.out.println("No data found.");
            }
        } catch (ScraperException e) {
            System.err.println("Error during scraping: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Cause: " + e.getCause().getMessage());
            }
        }
    }

    private static void saveToCsv() {
        if (currentResults.isEmpty()) {
            System.out.println("No data to save. Please scrape some data first.");
            return;
        }
        try {
            exportService.exportToCsv(currentResults);
        } catch (ScraperException e) {
            System.err.println("Error saving to CSV: " + e.getMessage());
        }
    }

    private static void saveToTxt() {
        if (currentResults.isEmpty()) {
            System.out.println("No data to save. Please scrape some data first.");
            return;
        }
        try {
            exportService.exportToTxt(currentResults);
        } catch (ScraperException e) {
            System.err.println("Error saving to TXT: " + e.getMessage());
        }
    }

    private static void searchData() {
        if (currentResults.isEmpty()) {
            System.out.println("No data to search. Please scrape some data first.");
            return;
        }
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine();
        List<ScrapedItem> searchResults = searchService.search(currentResults, keyword);
        
        System.out.println("\nSearch Results for '" + keyword + "': " + searchResults.size() + " items found.");
        TablePrinter.printTable(searchResults);
    }

    private static void clearData() {
        currentResults.clear();
        currentSource = "None";
        lastScrapeTime = "Never";
        ScrapedItem.resetIdCounter();
        System.out.println("Results cleared successfully.");
    }
}
