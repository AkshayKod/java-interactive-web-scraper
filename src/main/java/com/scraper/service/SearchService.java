package com.scraper.service;

import com.scraper.model.ScrapedItem;

import java.util.ArrayList;
import java.util.List;

public class SearchService {

    public List<ScrapedItem> search(List<ScrapedItem> items, String keyword) {
        List<ScrapedItem> results = new ArrayList<>();
        if (items == null || items.isEmpty()) {
            return results;
        }

        for (ScrapedItem item : items) {
            if (item.matches(keyword)) {
                results.add(item);
            }
        }
        return results;
    }
}
