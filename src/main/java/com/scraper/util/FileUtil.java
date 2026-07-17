package com.scraper.util;

import com.scraper.exception.ScraperException;

import java.io.File;

public class FileUtil {

    private static final String DATA_DIR = "data";

    /**
     * Ensures the data directory exists. If it doesn't, it creates it.
     */
    public static void ensureDataDirectoryExists() throws ScraperException {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (!created) {
                throw new ScraperException("Failed to create data directory.");
            }
        }
    }
}
