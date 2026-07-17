package com.scraper.util;

import com.scraper.model.ScrapedItem;

import java.util.List;

public class TablePrinter {

    public static void printTable(List<ScrapedItem> items) {
        if (items == null || items.isEmpty()) {
            System.out.println("No data to display.");
            return;
        }

        // Use the first item to determine the table structure
        ScrapedItem firstItem = items.get(0);
        String[] headers = firstItem.getHeaders();
        
        // Find maximum width for each column
        int[] columnWidths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            columnWidths[i] = headers[i].length();
        }

        for (ScrapedItem item : items) {
            String[] rowValues = item.getRowValues();
            for (int i = 0; i < rowValues.length; i++) {
                if (rowValues[i] != null && rowValues[i].length() > columnWidths[i]) {
                    columnWidths[i] = rowValues[i].length();
                }
            }
        }

        // Print table
        int totalWidth = 0;
        for (int w : columnWidths) {
            totalWidth += w + 3; // padding and separator
        }
        
        printSeparator(totalWidth);
        printRow(headers, columnWidths);
        printSeparator(totalWidth);

        for (ScrapedItem item : items) {
            printRow(item.getRowValues(), columnWidths);
        }
        
        printSeparator(totalWidth);
    }

    private static void printRow(String[] rowData, int[] columnWidths) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rowData.length; i++) {
            String value = rowData[i] != null ? rowData[i] : "";
            sb.append(String.format("%-" + columnWidths[i] + "s | ", value));
        }
        System.out.println(sb.toString());
    }

    private static void printSeparator(int width) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < width; i++) {
            sb.append("-");
        }
        System.out.println(sb.toString());
    }
}
