public enum PropertyType {
    HOUSE("House"),
    APARTMENT("Apartment"),
    VILLA("Villa"),
    CONDO("Condo"),
    TOWNHOUSE("Townhouse"),
    STUDIO("Studio");

    private final String displayName;

    PropertyType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
