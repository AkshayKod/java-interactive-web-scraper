package com.scraper.model;

public class NewsItem extends ScrapedItem {
    private String headline;
    private String link;
    private String source;

    public NewsItem(String headline, String link, String source) {
        super();
        this.headline = headline;
        this.link = link;
        this.source = source;
    }

    public String getHeadline() { return headline; }
    public String getLink() { return link; }
    public String getSource() { return source; }

    @Override
    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lowerKeyword = keyword.toLowerCase();
        return headline.toLowerCase().contains(lowerKeyword) ||
               source.toLowerCase().contains(lowerKeyword);
    }

    @Override
    public String toCsv() {
        String escapedHeadline = headline.replace("\"", "\"\"");
        return String.format("%d,\"%s\",\"%s\",\"%s\"", getId(), escapedHeadline, link, source);
    }

    @Override
    public String[] getHeaders() {
        return new String[]{"ID", "Headline", "Link", "Source"};
    }

    @Override
    public String[] getRowValues() {
        String shortHeadline = headline.length() > 50 ? headline.substring(0, 47) + "..." : headline;
        String shortLink = link.length() > 30 ? link.substring(0, 27) + "..." : link;
        return new String[]{String.valueOf(getId()), shortHeadline, shortLink, source};
    }

    @Override
    public String toString() {
        return String.format("NewsItem{id=%d, headline='%s', source='%s'}", getId(), headline, source);
    }
}
