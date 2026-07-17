package com.scraper.scraper;

import com.scraper.exception.ScraperException;
import com.scraper.model.BookItem;
import com.scraper.model.ScrapedItem;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookScraper implements WebScraper {

    private static final String URL = "https://books.toscrape.com/";
    private static final int TIMEOUT_MS = 10000;

    @Override
    public List<ScrapedItem> scrape() throws ScraperException {
        List<ScrapedItem> books = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(URL).timeout(TIMEOUT_MS).get();
            Elements bookElements = doc.select(".product_pod");

            if (bookElements.isEmpty()) {
                throw new ScraperException("No books found on the page.");
            }

            for (Element bookElement : bookElements) {
                String title = bookElement.select("h3 a").attr("title");
                if (title == null || title.isEmpty()) {
                    title = bookElement.select("h3 a").text();
                }
                
                String price = bookElement.select(".price_color").text();
                
                // Extracting rating from class name (e.g. "star-rating Three")
                String rating = "Unknown";
                Element ratingElement = bookElement.selectFirst(".star-rating");
                if (ratingElement != null) {
                    String className = ratingElement.className();
                    rating = className.replace("star-rating", "").trim();
                }

                books.add(new BookItem(title, price, rating));
            }
        } catch (IOException e) {
            throw new ScraperException("Failed to fetch data from " + URL + " due to network error.", e);
        } catch (Exception e) {
            throw new ScraperException("An unexpected error occurred during scraping.", e);
        }
        return books;
    }

    @Override
    public String getSourceName() {
        return "Books to Scrape (" + URL + ")";
    }
}
