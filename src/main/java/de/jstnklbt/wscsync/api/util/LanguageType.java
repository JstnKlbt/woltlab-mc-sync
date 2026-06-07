package de.jstnklbt.wscsync.api.util;

public enum LanguageType {
    GERMAN("german"), ENGLISH("english");

    private String language;

    LanguageType(String language) {
        this.language = language;
    }

    public String getLanguage() {
        return this.language;
    }
}
