package com.scraper.model;

import java.util.stream.Collectors;
import java.util.List;

public class QuoteItem extends ScrapedItem {
    private String text;
    private String author;
    private List<String> tags;

    public QuoteItem(String text, String author, List<String> tags) {
        super();
        this.text = text;
        this.author = author;
        this.tags = tags;
    }

    public String getText() { return text; }
    public String getAuthor() { return author; }
    public List<String> getTags() { return tags; }

    @Override
    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lowerKeyword = keyword.toLowerCase();
        return text.toLowerCase().contains(lowerKeyword) ||
               author.toLowerCase().contains(lowerKeyword) ||
               tags.stream().anyMatch(t -> t.toLowerCase().contains(lowerKeyword));
    }

    @Override
    public String toCsv() {
        String tagsStr = tags.stream().collect(Collectors.joining("|"));
        // Escape quotes for CSV
        String escapedText = text.replace("\"", "\"\"");
        return String.format("%d,\"%s\",\"%s\",\"%s\"", getId(), escapedText, author, tagsStr);
    }

    @Override
    public String[] getHeaders() {
        return new String[]{"ID", "Text", "Author", "Tags"};
    }

    @Override
    public String[] getRowValues() {
        String tagsStr = tags.stream().collect(Collectors.joining(", "));
        // Truncate text for table view if too long
        String shortText = text.length() > 50 ? text.substring(0, 47) + "..." : text;
        return new String[]{String.valueOf(getId()), shortText, author, tagsStr};
    }

    @Override
    public String toString() {
        return String.format("QuoteItem{id=%d, author='%s', text='%s'}", getId(), author, text);
    }
}
