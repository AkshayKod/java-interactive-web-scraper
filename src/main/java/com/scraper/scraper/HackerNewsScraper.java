package com.scraper.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.NewsItem;
import com.scraper.model.ScrapedItem;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HackerNewsScraper implements WebScraper {

    private static final String URL = "https://news.ycombinator.com/";
    private static final int TIMEOUT_MS = 10000;

    @Override
    public List<ScrapedItem> scrape() throws ScraperException {
        List<ScrapedItem> newsList = new ArrayList<>();
        try {
            // Need to set a user agent as some sites block default Java user agents
            Document doc = Jsoup.connect(URL)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(TIMEOUT_MS)
                    .get();
            
            Elements storyElements = doc.select(".athing");

            if (storyElements.isEmpty()) {
                throw new ScraperException("No news found on the page.");
            }

            for (Element story : storyElements) {
                Element titleline = story.selectFirst(".titleline > a");
                if (titleline != null) {
                    String headline = titleline.text();
                    String link = titleline.attr("href");
                    
                    Element sitebit = story.selectFirst(".sitestr");
                    String source = (sitebit != null) ? sitebit.text() : "news.ycombinator.com";

                    newsList.add(new NewsItem(headline, link, source));
                }
            }
        } catch (IOException e) {
            throw new ScraperException("Failed to fetch data from " + URL + " due to network error.", e);
        } catch (Exception e) {
            throw new ScraperException("An unexpected error occurred during scraping.", e);
        }
        return newsList;
    }

    @Override
    public String getSourceName() {
        return "Hacker News (" + URL + ")";
    }
}
