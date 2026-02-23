package com.example.basicdatabaseusage;

/**
 * Data model representing one row in the user_preferences table.
 * Step 1 — Defines the schema in object form.
 */
public class UserPreference {

    private long    id;
    private String  username;
    private String  theme;
    private String  fontSize;
    private boolean notificationsOn;
    private String  createdAt;

    /** Full constructor (used when reading from DB). */
    public UserPreference(long id, String username, String theme,
                          String fontSize, boolean notificationsOn, String createdAt) {
        this.id              = id;
        this.username        = username;
        this.theme           = theme;
        this.fontSize        = fontSize;
        this.notificationsOn = notificationsOn;
        this.createdAt       = createdAt;
    }

    /** Convenience constructor (used when inserting — id assigned by SQLite). */
    public UserPreference(String username, String theme,
                          String fontSize, boolean notificationsOn, String createdAt) {
        this(-1, username, theme, fontSize, notificationsOn, createdAt);
    }

    // ── Getters & Setters ──

    public long    getId()               { return id; }
    public void    setId(long id)        { this.id = id; }

    public String  getUsername()         { return username; }
    public void    setUsername(String v) { this.username = v; }

    public String  getTheme()            { return theme; }
    public void    setTheme(String v)    { this.theme = v; }

    public String  getFontSize()         { return fontSize; }
    public void    setFontSize(String v) { this.fontSize = v; }

    public boolean isNotificationsOn()           { return notificationsOn; }
    public void    setNotificationsOn(boolean v) { this.notificationsOn = v; }

    public String  getCreatedAt()         { return createdAt; }
    public void    setCreatedAt(String v) { this.createdAt = v; }

    @Override
    public String toString() {
        return "UserPreference{id=" + id
                + ", username='" + username + '\''
                + ", theme='" + theme + '\''
                + ", fontSize='" + fontSize + '\''
                + ", notifs=" + notificationsOn
                + ", createdAt='" + createdAt + '\''
                + '}';
    }
}
