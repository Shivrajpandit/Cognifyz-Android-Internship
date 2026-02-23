package com.example.listdisplay;

/**
 * Simple data model representing one item in the list.
 */
public class ListItem {

    private final String emoji;
    private final String name;
    private final String description;

    public ListItem(String emoji, String name, String description) {
        this.emoji = emoji;
        this.name = name;
        this.description = description;
    }

    public String getEmoji()       { return emoji; }
    public String getName()        { return name; }
    public String getDescription() { return description; }
}
