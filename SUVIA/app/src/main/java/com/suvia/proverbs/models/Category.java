package com.suvia.proverbs.models;

/**
 * Simple model class representing one proverb category card.
 */
public class Category {

    private final String name;
    private final String tamilName;
    private final String subtitle;

    public Category(String name, String tamilName, String subtitle) {
        this.name = name;
        this.tamilName = tamilName;
        this.subtitle = subtitle;
    }

    public String getName() {
        return name;
    }

    public String getTamilName() {
        return tamilName;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
