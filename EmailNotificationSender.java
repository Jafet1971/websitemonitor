package de.fra_uas.websitemonitor.model;

/**
 * Represents a website being monitored.
 */
public class Website {
    private String url;
    private String lastKnownContent;
    private long lastCheckedTimestamp;

    public Website(String url) {
        this.url = url;
        this.lastKnownContent = "";
        this.lastCheckedTimestamp = 0;
    }

    public String getUrl() { return url; }

    public String getLastKnownContent() { return lastKnownContent; }

    public void setLastKnownContent(String content) {
        this.lastKnownContent = content;
    }

    public long getLastCheckedTimestamp() { return lastCheckedTimestamp; }

    public void setLastCheckedTimestamp(long timestamp) {
        this.lastCheckedTimestamp = timestamp;
    }
}
