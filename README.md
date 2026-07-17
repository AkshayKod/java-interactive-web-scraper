# Interactive Web Scraper

## Project Overview
The Interactive Web Scraper is a professional, production-quality Java application designed to fetch data from various public websites and present it in a clean, user-friendly console format. It provides an interactive menu allowing users to choose the type of data they wish to scrape, search through the results, and export the data to CSV or TXT formats.

## Features
- **Interactive CLI Menu**: Easy to use console interface.
- **Multiple Data Sources**:
  - Scrape Quotes from `quotes.toscrape.com`
  - Scrape Books (Products) from `books.toscrape.com`
  - Scrape News Headlines from Hacker News (`news.ycombinator.com`)
- **Data Export**: Save scraped data locally to `CSV` and `TXT` formats.
- **Search Functionality**: Search through scraped results by keyword, title, author, etc.
- **Formatted Output**: Presents scraped information in a well-formatted console table.
- **Robust Error Handling**: Gracefully handles network issues, parsing errors, and invalid inputs.

## Technologies Used
- **Java 17**: Core programming language.
- **Maven**: Dependency management and build tool.
- **JSoup (1.17.2)**: HTML parser for web scraping.
- **JUnit 5**: Unit testing framework.
- **Apache Commons CSV (1.10.0)**: For reliable CSV exports.

## Project Structure
```
InteractiveWebScraper/
│
├── src/main/java/com/scraper/
│   ├── Main.java                        # Entry point and CLI Menu
│   ├── model/                           # Data models (ScrapedItem, QuoteItem, BookItem, NewsItem)
│   ├── scraper/                         # Scraping logic (WebScraper interface, implementations)
│   ├── service/                         # Business logic (ExportService, SearchService)
│   ├── util/                            # Utilities (TablePrinter, FileUtil)
│   └── exception/                       # Custom exceptions (ScraperException)
│
├── src/test/java/com/scraper/           # Unit tests
├── data/                                # Directory for exported files
├── pom.xml                              # Maven configuration
├── README.md                            # Project documentation
└── .gitignore                           # Git ignore rules
```

## Installation
1. Ensure you have Java 17 or higher and Maven installed.
2. Clone or download the repository.
3. Open a terminal and navigate to the `InteractiveWebScraper` directory.
4. Compile the project using Maven:
   ```bash
   mvn clean install
   ```

## How to Run
Run the executable JAR created by Maven:
```bash
java -jar target/InteractiveWebScraper-1.0-SNAPSHOT.jar
```
Or run directly using Maven:
```bash
mvn exec:java -Dexec.mainClass="com.scraper.Main"
```

## Sample Output
```
=====================================
      INTERACTIVE WEB SCRAPER
=====================================
1. Scrape News Headlines
2. Scrape Product Information
3. Scrape Quotes
4. Scrape Book Information
5. Save Results to CSV
6. Save Results to TXT
7. Search Results
8. Clear Results
9. Exit
-------------------------------------
Current Source: None
Total Records: 0
Last Scraped: Never
=====================================
Enter your choice: 3

Scraping data from Quotes to Scrape (https://quotes.toscrape.com/)...
Successfully scraped 10 items.
---------------------------------------------------------------------------------------------------------------------------
ID | Text                                              | Author               | Tags                                      | 
---------------------------------------------------------------------------------------------------------------------------
1  | “The world as we have created it is a process ... | Albert Einstein      | change, deep-thoughts, thinking, world    | 
2  | “It is our choices, Harry, that show what we t... | J.K. Rowling         | abilities, choices                        | 
...
```

## Future Enhancements
- **JavaFX GUI**: Create a modern desktop interface.
- **Spring Boot REST API**: Expose scraping functionality over HTTP.
- **Multi-threaded Scraping**: Scrape multiple pages concurrently for faster performance.
- **Database Integration**: Store results in MySQL or PostgreSQL instead of flat files.
- **Scheduled Scraping**: Run scraping tasks periodically.
- **PDF Export**: Allow exporting results to PDF documents.
- **Charts and Analytics**: Analyze scraped data (e.g., average prices, sentiment analysis on quotes).
