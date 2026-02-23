package com.example.fetchanddisplaydata;

/**
 * Data model representing a single tech article fetched/displayed in Task 5.
 */
public class Article {

    private final String title;
    private final String summary;
    private final String category;
    private final String author;
    private final String authorEmoji;
    private final String readTime;

    public Article(String title, String summary, String category,
                   String author, String authorEmoji, String readTime) {
        this.title       = title;
        this.summary     = summary;
        this.category    = category;
        this.author      = author;
        this.authorEmoji = authorEmoji;
        this.readTime    = readTime;
    }

    public String getTitle()       { return title; }
    public String getSummary()     { return summary; }
    public String getCategory()    { return category; }
    public String getAuthor()      { return author; }
    public String getAuthorEmoji() { return authorEmoji; }
    public String getReadTime()    { return readTime; }
}
