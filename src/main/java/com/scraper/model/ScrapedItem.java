package com.scraper.model;

/**
 * Base abstract class representing a single scraped item.
 */
public abstract class ScrapedItem {
    
    // Using an ID can be helpful for tabular display
    private static int globalIdCounter = 1;
    private int id;

    public ScrapedItem() {
        this.id = globalIdCounter++;
    }
    
    public int getId() {
        return id;
    }
    
    /**
     * Used for resetting the ID counter when clearing results.
     */
    public static void resetIdCounter() {
        globalIdCounter = 1;
    }

    /**
     * Checks if this item matches a search keyword.
     * @param keyword the keyword to search for
     * @return true if the item matches the keyword, false otherwise
     */
    public abstract boolean matches(String keyword);

    /**
     * Returns a CSV representation of the item.
     * @return CSV string format of the item
     */
    public abstract String toCsv();
    
    /**
     * Returns an array of string headers for the specific type of item (used for tables/CSV).
     * @return Array of column headers
     */
    public abstract String[] getHeaders();
    
    /**
     * Returns an array of string values corresponding to the headers.
     * @return Array of column values
     */
    public abstract String[] getRowValues();
}
