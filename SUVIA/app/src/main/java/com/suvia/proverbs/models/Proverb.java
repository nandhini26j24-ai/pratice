package com.suvia.proverbs.models;

/**
 * Simple model class representing one bilingual Tamil & English proverb.
 */
public class Proverb {

    private int id;
    private String tamilText;
    private String transliteration;
    private String englishText;
    private String tamilMeaning;
    private String meaning;
    private String exampleUsage;
    private String category;
    private boolean favorite;

    public Proverb() {
    }

    public Proverb(int id,
                   String tamilText,
                   String transliteration,
                   String englishText,
                   String tamilMeaning,
                   String meaning,
                   String exampleUsage,
                   String category,
                   boolean favorite) {
        this.id = id;
        this.tamilText = tamilText;
        this.transliteration = transliteration;
        this.englishText = englishText;
        this.tamilMeaning = tamilMeaning;
        this.meaning = meaning;
        this.exampleUsage = exampleUsage;
        this.category = category;
        this.favorite = favorite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTamilText() {
        return tamilText;
    }

    public void setTamilText(String tamilText) {
        this.tamilText = tamilText;
    }

    public String getTransliteration() {
        return transliteration;
    }

    public void setTransliteration(String transliteration) {
        this.transliteration = transliteration;
    }

    public String getEnglishText() {
        return englishText;
    }

    public void setEnglishText(String englishText) {
        this.englishText = englishText;
    }

    public String getTamilMeaning() {
        return tamilMeaning;
    }

    public void setTamilMeaning(String tamilMeaning) {
        this.tamilMeaning = tamilMeaning;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getExampleUsage() {
        return exampleUsage;
    }

    public void setExampleUsage(String exampleUsage) {
        this.exampleUsage = exampleUsage;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
}
