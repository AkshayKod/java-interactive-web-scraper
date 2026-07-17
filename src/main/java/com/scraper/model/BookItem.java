package com.scraper.model;

public class BookItem extends ScrapedItem {
    private String title;
    private String price;
    private String rating;

    public BookItem(String title, String price, String rating) {
        super();
        this.title = title;
        this.price = price;
        this.rating = rating;
    }

    public String getTitle() { return title; }
    public String getPrice() { return price; }
    public String getRating() { return rating; }

    @Override
    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lowerKeyword = keyword.toLowerCase();
        return title.toLowerCase().contains(lowerKeyword) ||
               price.toLowerCase().contains(lowerKeyword) ||
               rating.toLowerCase().contains(lowerKeyword);
    }

    @Override
    public String toCsv() {
        String escapedTitle = title.replace("\"", "\"\"");
        return String.format("%d,\"%s\",\"%s\",\"%s\"", getId(), escapedTitle, price, rating);
    }

    @Override
    public String[] getHeaders() {
        return new String[]{"ID", "Title", "Price", "Rating"};
    }

    @Override
    public String[] getRowValues() {
        String shortTitle = title.length() > 40 ? title.substring(0, 37) + "..." : title;
        return new String[]{String.valueOf(getId()), shortTitle, price, rating};
    }

    @Override
    public String toString() {
        return String.format("BookItem{id=%d, title='%s', price='%s', rating='%s'}", getId(), title, price, rating);
    }
}
