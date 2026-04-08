import java.util.*;
import java.util.stream.*;

public class PropertyRepository {
    private final Map<String, Property> properties = new LinkedHashMap<>();

    public boolean add(Property p) {
        if (properties.containsKey(p.getId())) return false;
        properties.put(p.getId(), p);
        return true;
    }

    public Optional<Property> findById(String id) {
        return Optional.ofNullable(properties.get(id));
    }

    public boolean update(Property p) {
        if (!properties.containsKey(p.getId())) return false;
        properties.put(p.getId(), p);
        return true;
    }

    public boolean delete(String id) {
        return properties.remove(id) != null;
    }

    public List<Property> findAll() {
        return new ArrayList<>(properties.values());
    }

    public List<Property> search(SearchCriteria criteria) {
        return properties.values().stream()
                .filter(criteria::matches)
                .collect(Collectors.toList());
    }

    public boolean existsById(String id) {
        return properties.containsKey(id);
    }

    public int count() {
        return properties.size();
    }

    public String generateNextId() {
        int max = properties.keySet().stream()
                .filter(k -> k.startsWith("P"))
                .mapToInt(k -> {
                    try { return Integer.parseInt(k.substring(1)); }
                    catch (NumberFormatException e) { return 0; }
                }).max().orElse(0);
        return String.format("P%03d", max + 1);
    }

    // Statistics
    public DoubleSummaryStatistics priceStats() {
        return properties.values().stream()
                .mapToDouble(Property::getPrice)
                .summaryStatistics();
    }

    public Map<PropertyType, Long> countByType() {
        return properties.values().stream()
                .collect(Collectors.groupingBy(Property::getType, Collectors.counting()));
    }

    public Map<PropertyStatus, Long> countByStatus() {
        return properties.values().stream()
                .collect(Collectors.groupingBy(Property::getStatus, Collectors.counting()));
    }
}
