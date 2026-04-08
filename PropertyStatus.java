public enum PropertyStatus {
    AVAILABLE("Available"),
    SOLD("Sold"),
    RENTED("Rented"),
    PENDING("Pending");

    private final String displayName;

    PropertyStatus(String displayName) {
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
