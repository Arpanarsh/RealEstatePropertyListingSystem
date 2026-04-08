import java.util.*;

public class Main {
    public static void main(String[] args) {
        PropertyListingSystem system = new PropertyListingSystem();

        // Seed sample data
        system.addProperty(new Property("P001", "Sunset Villa", PropertyType.VILLA,
                "123 Palm Avenue, Beverly Hills, CA", 4, 3, 3200, 2850000.0,
                PropertyStatus.AVAILABLE, "Luxurious villa with ocean views, private pool, and modern kitchen."));

        system.addProperty(new Property("P002", "Downtown Loft", PropertyType.APARTMENT,
                "88 Urban Street, New York, NY", 2, 2, 1100, 975000.0,
                PropertyStatus.AVAILABLE, "Stylish open-plan loft in the heart of Manhattan."));

        system.addProperty(new Property("P003", "Green Meadows", PropertyType.HOUSE,
                "45 Oak Lane, Austin, TX", 3, 2, 2100, 540000.0,
                PropertyStatus.SOLD, "Charming family home with a large backyard and updated appliances."));

        system.addProperty(new Property("P004", "Harbor View Condo", PropertyType.CONDO,
                "12 Marina Blvd, San Francisco, CA", 1, 1, 780, 680000.0,
                PropertyStatus.AVAILABLE, "Modern condo with stunning bay views and concierge service."));

        system.addProperty(new Property("P005", "Mountain Retreat", PropertyType.VILLA,
                "7 Ridge Road, Aspen, CO", 5, 4, 4800, 4200000.0,
                PropertyStatus.RENTED, "Spectacular mountain villa with ski-in/ski-out access."));

        system.addProperty(new Property("P006", "Riverside Townhouse", PropertyType.TOWNHOUSE,
                "33 River Walk, Chicago, IL", 3, 2, 1950, 420000.0,
                PropertyStatus.AVAILABLE, "Beautiful townhouse steps from the river with rooftop terrace."));

        system.addProperty(new Property("P007", "Studio Central", PropertyType.APARTMENT,
                "200 Central Ave, Seattle, WA", 0, 1, 480, 295000.0,
                PropertyStatus.AVAILABLE, "Efficient studio apartment in vibrant Capitol Hill neighborhood."));

        system.addProperty(new Property("P008", "Lakefront Estate", PropertyType.HOUSE,
                "1 Lakeshore Dr, Lake Geneva, WI", 6, 5, 6200, 3100000.0,
                PropertyStatus.AVAILABLE, "Magnificent lakefront estate with private dock and boathouse."));

        // Launch interactive menu
        system.runInteractiveMenu();
    }
}
