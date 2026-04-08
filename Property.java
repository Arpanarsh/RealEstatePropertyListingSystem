import java.text.NumberFormat;
import java.util.Locale;

public class Property {
    private String id;
    private String name;
    private PropertyType type;
    private String address;
    private int bedrooms;
    private int bathrooms;
    private double areaSqFt;
    private double price;
    private PropertyStatus status;
    private String description;

    public Property(String id, String name, PropertyType type, String address,
                    int bedrooms, int bathrooms, double areaSqFt,
                    double price, PropertyStatus status, String description) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.address = address;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.areaSqFt = areaSqFt;
        this.price = price;
        this.status = status;
        this.description = description;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public PropertyType getType() { return type; }
    public String getAddress() { return address; }
    public int getBedrooms() { return bedrooms; }
    public int getBathrooms() { return bathrooms; }
    public double getAreaSqFt() { return areaSqFt; }
    public double getPrice() { return price; }
    public PropertyStatus getStatus() { return status; }
    public String getDescription() { return description; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setType(PropertyType type) { this.type = type; }
    public void setAddress(String address) { this.address = address; }
    public void setBedrooms(int bedrooms) { this.bedrooms = bedrooms; }
    public void setBathrooms(int bathrooms) { this.bathrooms = bathrooms; }
    public void setAreaSqFt(double areaSqFt) { this.areaSqFt = areaSqFt; }
    public void setPrice(double price) { this.price = price; }
    public void setStatus(PropertyStatus status) { this.status = status; }
    public void setDescription(String description) { this.description = description; }

    public String getFormattedPrice() {
        NumberFormat fmt = NumberFormat.getCurrencyInstance(Locale.US);
        return fmt.format(price);
    }

    public String getSummaryLine() {
        return String.format("%-6s | %-22s | %-12s | %3d bd / %d ba | %6.0f sqft | %-14s | %s",
                id, truncate(name, 22), type.getDisplayName(),
                bedrooms, bathrooms, areaSqFt,
                getFormattedPrice(), status.getDisplayName());
    }

    public void printDetails() {
        String border = "═".repeat(60);
        System.out.println("\n╔" + border + "╗");
        System.out.printf("║  %-58s║%n", "🏠 " + name + " [" + id + "]");
        System.out.println("╠" + border + "╣");
        System.out.printf("║  %-20s %-38s║%n", "Type:", type.getDisplayName());
        System.out.printf("║  %-20s %-38s║%n", "Status:", status.getDisplayName());
        System.out.printf("║  %-20s %-38s║%n", "Price:", getFormattedPrice());
        System.out.printf("║  %-20s %-38s║%n", "Address:", truncate(address, 38));
        System.out.printf("║  %-20s %-38s║%n", "Bedrooms:", bedrooms);
        System.out.printf("║  %-20s %-38s║%n", "Bathrooms:", bathrooms);
        System.out.printf("║  %-20s %-38s║%n", "Area (sq ft):", String.format("%.0f", areaSqFt));
        System.out.println("╠" + border + "╣");
        System.out.printf("║  Description:%n");
        // Word-wrap description
        String[] words = description.split(" ");
        StringBuilder line = new StringBuilder("║  ");
        for (String word : words) {
            if (line.length() + word.length() + 1 > 61) {
                System.out.printf("%-62s║%n", line.toString());
                line = new StringBuilder("║  " + word + " ");
            } else {
                line.append(word).append(" ");
            }
        }
        if (line.length() > 3) {
            System.out.printf("%-62s║%n", line.toString());
        }
        System.out.println("╚" + border + "╝");
    }

    private String truncate(String s, int max) {
        return s.length() > max ? s.substring(0, max - 2) + ".." : s;
    }
}
