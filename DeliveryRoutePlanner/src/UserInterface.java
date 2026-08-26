import Dijkstra.Dijkstra;

import java.text.SimpleDateFormat;
import java.util.*;
import java.sql.*;
import java.io.FileWriter;
import java.util.Date;

public class UserInterface {
    private Graph graph;
    private DatabaseManager dbManager;
    private Scanner scanner;
    private Map<Integer, String> locationNames; // Map to store location IDs to names

    public UserInterface() {
        this.graph = new Graph();  // Auto-initializes graph and DB
        this.dbManager = new DatabaseManager();
        this.scanner = new Scanner(System.in);
        this.locationNames = loadLocationNames();
    }

    // Load location names into a map for quick lookup
    private Map<Integer, String> loadLocationNames() {
        Map<Integer, String> names = new HashMap<>();
        try {
            ResultSet rs = dbManager.getLocations();
            while (rs.next()) {
                names.put(rs.getInt("location_id"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return names;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n=== Delivery Route Planner ===");
            System.out.println("1. List all locations");
            System.out.println("2. Find shortest path");
            System.out.println("3. Generate report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1: listLocations(); break;
                case 2: findShortestPath(); break;
                case 3: generateReport(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void listLocations() {
        try {
            ResultSet rs = dbManager.getLocations();
            System.out.println("\nAll Locations:");
            while (rs.next()) {
                System.out.printf("%d: %s (%.2f, %.2f)\n",
                        rs.getInt("location_id"),
                        rs.getString("name"),
                        rs.getFloat("latitude"),
                        rs.getFloat("longitude"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void findShortestPath() {
        listLocations();  // Show available locations
        System.out.print("\nEnter source location ID: ");
        int src = scanner.nextInt();
        System.out.print("Enter destination location ID: ");
        int dest = scanner.nextInt();

        // Validate input
        if (!locationNames.containsKey(src) || !locationNames.containsKey(dest)) {
            System.out.println("Invalid location IDs entered!");
            return;
        }

        int[] parent = new int[graph.getGraph().size()];
        int[] dist = Dijkstra.dijkstra(graph.getGraph().size(), src, graph.getGraph(), parent);

        if (dist[dest] == Integer.MAX_VALUE) {
            System.out.println("No path exists!");
            return;
        }

        List<Integer> path = Dijkstra.getPath(dest, parent);
        int travelTime = Dijkstra.calculateTravelTime(path, graph.getGraph());

        System.out.printf("\nShortest Path from %s to %s:\n",
                locationNames.get(src), locationNames.get(dest));
        System.out.printf("Distance: %d km, Time: %d mins\n", dist[dest], travelTime);
        System.out.print("Path: ");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(locationNames.get(path.get(i)));
            if (i < path.size() - 1) System.out.print(" → ");
        }
        System.out.println();
    }

    private void generateReport() {
        try (FileWriter writer = new FileWriter("report.txt")) {
            // Get source and destination from user
            listLocations();
            System.out.print("\nEnter source location ID for report: ");
            int src = scanner.nextInt();
            System.out.print("Enter destination location ID for report: ");
            int dest = scanner.nextInt();

            if (!locationNames.containsKey(src) || !locationNames.containsKey(dest)) {
                System.out.println("Invalid location IDs entered!");
                return;
            }

            // Calculate path
            int[] parent = new int[graph.getGraph().size()];
            int[] dist = Dijkstra.dijkstra(graph.getGraph().size(), src, graph.getGraph(), parent);

            if (dist[dest] == Integer.MAX_VALUE) {
                System.out.println("No path exists between these locations!");
                return;
            }

            List<Integer> path = Dijkstra.getPath(dest, parent);
            int travelTime = Dijkstra.calculateTravelTime(path, graph.getGraph());

            // Generate formatted report
            String separator = "---------------------------------------";
            writer.write("============= ROUTE REPORT =============\n");
            writer.write("From: " + locationNames.get(src) + "\n");
            writer.write("To: " + locationNames.get(dest) + "\n");
            writer.write("Date: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "\n");
            writer.write(separator + "\n");
            writer.write("Route Details:\n");

            // Build path string
            StringBuilder pathBuilder = new StringBuilder();
            for (int locationId : path) {
                pathBuilder.append(locationNames.get(locationId));
                if (locationId != dest) {
                    pathBuilder.append(" → ");
                }
            }
            writer.write(pathBuilder.toString() + "\n");
            writer.write(separator + "\n");
            writer.write("Total Distance: " + dist[dest] + " km\n");
            writer.write("Estimated Travel Time: " + travelTime + " mins\n");
            writer.write("=======================================\n");

            System.out.println("\nReport generated as 'report.txt'");
            System.out.println("Contents:\n");
            System.out.println("============= ROUTE REPORT =============");
            System.out.println("From: " + locationNames.get(src));
            System.out.println("To: " + locationNames.get(dest));
            System.out.println("Date: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            System.out.println(separator);
            System.out.println("Route Details:");
            System.out.println(pathBuilder.toString());
            System.out.println(separator);
            System.out.println("Total Distance: " + dist[dest] + " km");
            System.out.println("Estimated Travel Time: " + travelTime + " mins");
            System.out.println("=======================================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}