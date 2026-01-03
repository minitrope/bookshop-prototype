package dev.romaingauthier.bookshop.model;

public enum Category {
    FICTION("Fiction"),
    NON_FICTION("Non-fiction");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
