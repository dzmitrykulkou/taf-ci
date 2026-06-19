package com.tafs.config;

public enum BrowserType {
    CHROME,
    FIREFOX,
    IE,
    EDGE,
    SAFARI;

    public String value() {
        return this.name().toLowerCase();
    }
}
