import java.text.NumberFormat;
import java.util.*;
import java.util.stream.*;

public class PropertyListingSystem {

    private final PropertyRepository repo = new PropertyRepository();
    private final Scanner scanner = new Scanner(System.in);

    // ─────────────────────────── Public API ────────────────────────────
    public void addProperty(Property p) {
        repo.add(p);
    }

    // ─────────────────────────── Menu Loop ─────────────────────────────
    public void runInteractiveMenu() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = prompt("Enter choice").trim();
            switch (choice) {
                case "1" -> listAllProperties();
                case "2" -> addPropertyInteractive();
                case "3" -> viewPropertyDetails();
                case "4" -> updatePropertyInteractive();
                case "5" -> deletePropertyInteractive();
                case "6" -> searchProperties();
                case "7" -> filterByStatus();
                case "8" -> sortProperties();
                case "9" -> showStatistics();
                case "0" -> { running = false; printGoodbye(); }
                default  -> warn("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // ─────────────────────────── Display ───────────────────────────────
    private void printBanner() {
        System.out.println("\n");
        System.out.println("  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║       🏡  REAL ESTATE PROPERTY LISTING SYSTEM  🏡    ║");
        System.out.println("  ║              Manage. Search. Discover.               ║");
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│              MAIN MENU                  │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. List All Properties                 │");
        System.out.println("│  2. Add New Property                    │");
        System.out.println("│  3. View Property Details               │");
        System.out.println("│  4. Update Property                     │");
        System.out.println("│  5. Delete Property                     │");
        System.out.println("│  6. Search Properties                   │");
        System.out.println("│  7. Filter by Status                    │");
        System.out.println("│  8. Sort Properties                     │");
        System.out.println("│  9. Statistics & Summary                │");
        System.out.println("│  0. Exit                                │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    private void printGoodbye() {
        System.out.println("\n  ╔════════════════════════════════════════╗");
        System.out.println("  ║  Thank you for using PropertyListing!  ║");
        System.out.println("  ╚════════════════════════════════════════╝\n");
    }

    // ─────────────────────────── List All ──────────────────────────────
    private void listAllProperties() {
        List<Property> all = repo.findAll();
        if (all.isEmpty()) { warn("No properties in the system."); return; }
        printTableHeader();
        all.forEach(p -> System.out.println(p.getSummaryLine()));
        printTableFooter(all.size());
    }

    private void printTableHeader() {
        System.out.println("\n" + "─".repeat(100));
        System.out.printf("%-6s | %-22s | %-12s | %-12s | %-10s | %-14s | %s%n",
                "ID", "Name", "Type", "Beds/Baths", "Area sqft", "Price", "Status");
        System.out.println("─".repeat(100));
    }

    private void printTableFooter(int count) {
        System.out.println("─".repeat(100));
        System.out.printf("  Total: %d propert%s%n", count, count == 1 ? "y" : "ies");
    }

    // ─────────────────────────── Add ───────────────────────────────────
    private void addPropertyInteractive() {
        section("ADD NEW PROPERTY");
        String id = repo.generateNextId();
        System.out.println("  Auto-generated ID: " + id);

        String name        = prompt("Property name");
        PropertyType type  = pickEnum("Type", PropertyType.values());
        String address     = prompt("Address");
        int bedrooms       = promptInt("Bedrooms");
        int bathrooms      = promptInt("Bathrooms");
        double area        = promptDouble("Area (sq ft)");
        double price       = promptDouble("Price ($)");
        PropertyStatus st  = pickEnum("Status", PropertyStatus.values());
        String desc        = prompt("Description");

        Property p = new Property(id, name, type, address, bedrooms, bathrooms, area, price, st, desc);
        repo.add(p);
        success("Property '" + name + "' added with ID " + id);
    }

    // ─────────────────────────── View Details ──────────────────────────
    private void viewPropertyDetails() {
        section("VIEW PROPERTY DETAILS");
        String id = prompt("Enter Property ID");
        repo.findById(id.toUpperCase()).ifPresentOrElse(
                Property::printDetails,
                () -> warn("No property found with ID: " + id)
        );
    }

    // ─────────────────────────── Update ────────────────────────────────
    private void updatePropertyInteractive() {
        section("UPDATE PROPERTY");
        String id = prompt("Enter Property ID to update");
        Optional<Property> opt = repo.findById(id.toUpperCase());
        if (opt.isEmpty()) { warn("Property not found: " + id); return; }

        Property p = opt.get();
        p.printDetails();

        System.out.println("\nLeave blank to keep current value.");
        String name = prompt("New name [" + p.getName() + "]");
        if (!name.isBlank()) p.setName(name);

        String priceStr = prompt("New price [" + p.getFormattedPrice() + "]");
        if (!priceStr.isBlank()) {
            try { p.setPrice(Double.parseDouble(priceStr.replace(",", ""))); }
            catch (NumberFormatException e) { warn("Invalid price – kept original."); }
        }

        String statusStr = prompt("New status (AVAILABLE/SOLD/RENTED/PENDING) [" + p.getStatus() + "]");
        if (!statusStr.isBlank()) {
            try { p.setStatus(PropertyStatus.valueOf(statusStr.toUpperCase())); }
            catch (IllegalArgumentException e) { warn("Invalid status – kept original."); }
        }

        String desc = prompt("New description [kept if blank]");
        if (!desc.isBlank()) p.setDescription(desc);

        repo.update(p);
        success("Property " + id.toUpperCase() + " updated.");
    }

    // ─────────────────────────── Delete ────────────────────────────────
    private void deletePropertyInteractive() {
        section("DELETE PROPERTY");
        String id = prompt("Enter Property ID to delete");
        Optional<Property> opt = repo.findById(id.toUpperCase());
        if (opt.isEmpty()) { warn("Property not found: " + id); return; }

        opt.get().printDetails();
        String confirm = prompt("Are you sure you want to delete this property? (yes/no)");
        if (confirm.equalsIgnoreCase("yes")) {
            repo.delete(id.toUpperCase());
            success("Property " + id.toUpperCase() + " deleted.");
        } else {
            System.out.println("  Deletion cancelled.");
        }
    }

    // ─────────────────────────── Search ────────────────────────────────
    private void searchProperties() {
        section("SEARCH PROPERTIES");
        SearchCriteria criteria = new SearchCriteria();

        System.out.println("  Leave any field blank to skip that filter.\n");

        String keyword = prompt("Keyword (name/address/description)");
        if (!keyword.isBlank()) criteria.keyword(keyword);

        String typeStr = prompt("Type (HOUSE/APARTMENT/VILLA/CONDO/TOWNHOUSE/STUDIO)");
        if (!typeStr.isBlank()) {
            try { criteria.type(PropertyType.valueOf(typeStr.toUpperCase())); }
            catch (IllegalArgumentException e) { warn("Unknown type – ignored."); }
        }

        String minPriceStr = prompt("Min price");
        if (!minPriceStr.isBlank()) {
            try { criteria.minPrice(Double.parseDouble(minPriceStr)); }
            catch (NumberFormatException e) { warn("Invalid min price – ignored."); }
        }

        String maxPriceStr = prompt("Max price");
        if (!maxPriceStr.isBlank()) {
            try { criteria.maxPrice(Double.parseDouble(maxPriceStr)); }
            catch (NumberFormatException e) { warn("Invalid max price – ignored."); }
        }

        String bedsStr = prompt("Min bedrooms");
        if (!bedsStr.isBlank()) {
            try { criteria.minBedrooms(Integer.parseInt(bedsStr)); }
            catch (NumberFormatException e) { warn("Invalid bedrooms – ignored."); }
        }

        List<Property> results = criteria.isEmpty()
                ? repo.findAll()
                : repo.search(criteria);

        System.out.println("\n  Found " + results.size() + " result(s):");
        if (!results.isEmpty()) {
            printTableHeader();
            results.forEach(p -> System.out.println(p.getSummaryLine()));
            printTableFooter(results.size());
        }
    }

    // ─────────────────────────── Filter by Status ──────────────────────
    private void filterByStatus() {
        section("FILTER BY STATUS");
        PropertyStatus status = pickEnum("Status", PropertyStatus.values());
        List<Property> results = repo.search(new SearchCriteria().status(status));
        System.out.println("\n  Properties with status '" + status + "':");
        if (results.isEmpty()) { warn("No properties found."); return; }
        printTableHeader();
        results.forEach(p -> System.out.println(p.getSummaryLine()));
        printTableFooter(results.size());
    }

    // ─────────────────────────── Sort ──────────────────────────────────
    private void sortProperties() {
        section("SORT PROPERTIES");
        System.out.println("  Sort by:");
        System.out.println("  1. Price (ascending)");
        System.out.println("  2. Price (descending)");
        System.out.println("  3. Name (A–Z)");
        System.out.println("  4. Area (ascending)");
        System.out.println("  5. Bedrooms (descending)");
        String choice = prompt("Choose sort option");

        List<Property> sorted = new ArrayList<>(repo.findAll());
        switch (choice) {
            case "1" -> sorted.sort(Comparator.comparingDouble(Property::getPrice));
            case "2" -> sorted.sort(Comparator.comparingDouble(Property::getPrice).reversed());
            case "3" -> sorted.sort(Comparator.comparing(Property::getName, String.CASE_INSENSITIVE_ORDER));
            case "4" -> sorted.sort(Comparator.comparingDouble(Property::getAreaSqFt));
            case "5" -> sorted.sort(Comparator.comparingInt(Property::getBedrooms).reversed());
            default  -> { warn("Invalid choice."); return; }
        }

        printTableHeader();
        sorted.forEach(p -> System.out.println(p.getSummaryLine()));
        printTableFooter(sorted.size());
    }

    // ─────────────────────────── Statistics ────────────────────────────
    private void showStatistics() {
        section("STATISTICS & SUMMARY");
        NumberFormat fmt = NumberFormat.getCurrencyInstance(Locale.US);
        DoubleSummaryStatistics stats = repo.priceStats();

        System.out.println("  📊 PRICE STATISTICS");
        System.out.printf("     Total Properties  : %d%n", repo.count());
        System.out.printf("     Avg Price         : %s%n", fmt.format(stats.getAverage()));
        System.out.printf("     Min Price         : %s%n", fmt.format(stats.getMin()));
        System.out.printf("     Max Price         : %s%n", fmt.format(stats.getMax()));

        System.out.println("\n  🏷️  BY TYPE");
        repo.countByType().entrySet().stream()
                .sorted(Map.Entry.<PropertyType, Long>comparingByValue().reversed())
                .forEach(e -> System.out.printf("     %-14s : %d%n", e.getKey().getDisplayName(), e.getValue()));

        System.out.println("\n  📌 BY STATUS");
        repo.countByStatus().entrySet().stream()
                .sorted(Map.Entry.<PropertyStatus, Long>comparingByValue().reversed())
                .forEach(e -> System.out.printf("     %-14s : %d%n", e.getKey().getDisplayName(), e.getValue()));

        // Top 3 most expensive
        System.out.println("\n  🏆 TOP 3 MOST EXPENSIVE");
        repo.findAll().stream()
                .sorted(Comparator.comparingDouble(Property::getPrice).reversed())
                .limit(3)
                .forEach(p -> System.out.printf("     %-6s %-24s %s%n",
                        p.getId(), p.getName(), p.getFormattedPrice()));
    }

    // ─────────────────────────── Helpers ───────────────────────────────
    private String prompt(String message) {
        System.out.print("  > " + message + ": ");
        return scanner.nextLine();
    }

    private int promptInt(String message) {
        while (true) {
            try { return Integer.parseInt(prompt(message).trim()); }
            catch (NumberFormatException e) { warn("Please enter a valid integer."); }
        }
    }

    private double promptDouble(String message) {
        while (true) {
            try { return Double.parseDouble(prompt(message).trim().replace(",", "")); }
            catch (NumberFormatException e) { warn("Please enter a valid number."); }
        }
    }

    private <T extends Enum<T>> T pickEnum(String label, T[] values) {
        System.out.println("  " + label + " options:");
        for (int i = 0; i < values.length; i++) {
            System.out.printf("    %d. %s%n", i + 1, values[i]);
        }
        while (true) {
            try {
                int idx = Integer.parseInt(prompt("Choose 1-" + values.length).trim());
                if (idx >= 1 && idx <= values.length) return values[idx - 1];
            } catch (NumberFormatException ignored) {}
            warn("Please enter a number between 1 and " + values.length);
        }
    }

    private void section(String title) {
        System.out.println("\n  ══════════  " + title + "  ══════════");
    }

    private void warn(String msg) {
        System.out.println("  ⚠  " + msg);
    }

    private void success(String msg) {
        System.out.println("  ✔  " + msg);
    }
}
