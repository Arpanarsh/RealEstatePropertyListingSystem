public class SearchCriteria {
    private PropertyType type;
    private PropertyStatus status;
    private Double minPrice;
    private Double maxPrice;
    private Integer minBedrooms;
    private Double minArea;
    private String keyword;

    public SearchCriteria() {}

    // Fluent setters
    public SearchCriteria type(PropertyType t) { this.type = t; return this; }
    public SearchCriteria status(PropertyStatus s) { this.status = s; return this; }
    public SearchCriteria minPrice(double p) { this.minPrice = p; return this; }
    public SearchCriteria maxPrice(double p) { this.maxPrice = p; return this; }
    public SearchCriteria minBedrooms(int b) { this.minBedrooms = b; return this; }
    public SearchCriteria minArea(double a) { this.minArea = a; return this; }
    public SearchCriteria keyword(String k) { this.keyword = k; return this; }

    public boolean matches(Property p) {
        if (type != null && p.getType() != type) return false;
        if (status != null && p.getStatus() != status) return false;
        if (minPrice != null && p.getPrice() < minPrice) return false;
        if (maxPrice != null && p.getPrice() > maxPrice) return false;
        if (minBedrooms != null && p.getBedrooms() < minBedrooms) return false;
        if (minArea != null && p.getAreaSqFt() < minArea) return false;
        if (keyword != null && !keyword.isBlank()) {
            String kw = keyword.toLowerCase();
            if (!p.getName().toLowerCase().contains(kw)
                    && !p.getAddress().toLowerCase().contains(kw)
                    && !p.getDescription().toLowerCase().contains(kw)) return false;
        }
        return true;
    }

    public boolean isEmpty() {
        return type == null && status == null && minPrice == null
                && maxPrice == null && minBedrooms == null
                && minArea == null && (keyword == null || keyword.isBlank());
    }
}
