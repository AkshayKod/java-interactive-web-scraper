package com.scraper.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.QuoteItem;
import com.scraper.model.ScrapedItem;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuoteScraper implements WebScraper {

    private static final String URL = "https://quotes.toscrape.com/";
    private static final int TIMEOUT_MS = 10000;

    @Override
    public List<ScrapedItem> scrape() throws ScraperException {
        List<ScrapedItem> quotes = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(URL).timeout(TIMEOUT_MS).get();
            Elements quoteElements = doc.select(".quote");

            if (quoteElements.isEmpty()) {
                throw new ScraperException("No quotes found on the page.");
            }

            for (Element quoteElement : quoteElements) {
                String text = quoteElement.select(".text").text();
                String author = quoteElement.select(".author").text();
                Elements tagElements = quoteElement.select(".tags .tag");
                
                List<String> tags = new ArrayList<>();
                for (Element tag : tagElements) {
                    tags.add(tag.text());
                }

                quotes.add(new QuoteItem(text, author, tags));
            }
        } catch (IOException e) {
            throw new ScraperException("Failed to fetch data from " + URL + " due to network error.", e);
        } catch (Exception e) {
            throw new ScraperException("An unexpected error occurred during scraping.", e);
        }
        return quotes;
    }

    @Override
    public String getSourceName() {
        return "Quotes to Scrape (" + URL + ")";
    }
}
