import Dijkstra.Route;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Graph {
    private ArrayList<ArrayList<Route>> graph;
    private DatabaseManager dbManager;

    public Graph() {
        this.graph = new ArrayList<>();
        this.dbManager = new DatabaseManager();
        initializeGraph();
    }

    private void initializeGraph() {
        // Add all 15 Pune locations (nodes 0-14)
        addLocation(0, "Bibwewadi", 18.4625f, 73.8675f);
        addLocation(1, "Katraj", 18.4522f, 73.8656f);
        addLocation(2, "Hadapsar", 18.4967f, 73.9417f);
        addLocation(3, "City Pride", 18.4760f, 73.8810f);
        addLocation(4, "Sinhagad", 18.3667f, 73.7500f);
        addLocation(5, "Swargate", 18.4989f, 73.8539f);
        addLocation(6, "Kothrud", 18.5067f, 73.8072f);
        addLocation(7, "Pune Station", 18.5204f, 73.8567f);
        addLocation(8, "Viman Nagar", 18.5689f, 73.9194f);
        addLocation(9, "Wagholi", 18.5769f, 73.9769f);
        addLocation(10, "Hinjewadi", 18.5928f, 73.7372f);
        addLocation(11, "Ma.Na.Pa", 18.5236f, 73.8478f);
        addLocation(12, "Bhosari", 18.6250f, 73.8444f);
        addLocation(13, "Alandi", 18.6786f, 73.9028f);
        addLocation(14, "Lohagaon", 18.5997f, 73.9089f);

        // Add all 46 directed edges (connections)
        // Node 0: Bibwewadi
        addRoute(0, 1, 2);   // Bibwewadi -> Katraj
        addRoute(0, 2, 12);  // Bibwewadi -> Hadapsar
        addRoute(0, 3, 3);   // Bibwewadi -> City Pride

        // Node 1: Katraj
        addRoute(1, 0, 2);   // Katraj -> Bibwewadi
        addRoute(1, 3, 4);   // Katraj -> City Pride
        addRoute(1, 4, 27);  // Katraj -> Sinhagad
        addRoute(1, 6, 12);  // Katraj -> Kothrud

        // Node 2: Hadapsar
        addRoute(2, 0, 12);  // Hadapsar -> Bibwewadi
        addRoute(2, 9, 11);  // Hadapsar -> Wagholi
        addRoute(2, 5, 9);   // Hadapsar -> Swargate

        // Node 3: City Pride
        addRoute(3, 5, 3);   // City Pride -> Swargate
        addRoute(3, 0, 3);   // City Pride -> Bibwewadi
        addRoute(3, 1, 4);   // City Pride -> Katraj

        // Node 4: Sinhagad
        addRoute(4, 1, 27);  // Sinhagad -> Katraj
        addRoute(4, 6, 28);  // Sinhagad -> Kothrud

        // Node 5: Swargate
        addRoute(5, 3, 3);   // Swargate -> City Pride
        addRoute(5, 6, 8);   // Swargate -> Kothrud
        addRoute(5, 2, 9);   // Swargate -> Hadapsar
        addRoute(5, 10, 19); // Swargate -> Hinjewadi
        addRoute(5, 11, 3);  // Swargate -> Ma.Na.Pa
        addRoute(5, 7, 5);   // Swargate -> Pune Station

        // Node 6: Kothrud
        addRoute(6, 5, 8);   // Kothrud -> Swargate
        addRoute(6, 1, 12);  // Kothrud -> Katraj
        addRoute(6, 4, 28);  // Kothrud -> Sinhagad
        addRoute(6, 10, 16); // Kothrud -> Hinjewadi

        // Node 7: Pune Station
        addRoute(7, 8, 8);   // Pune Station -> Viman Nagar
        addRoute(7, 11, 3);  // Pune Station -> Ma.Na.Pa
        addRoute(7, 5, 5);   // Pune Station -> Swargate
        addRoute(7, 13, 20); // Pune Station -> Alandi

        // Node 8: Viman Nagar
        addRoute(8, 7, 20);  // Viman Nagar -> Pune Station
        addRoute(8, 9, 8);   // Viman Nagar -> Wagholi
        addRoute(8, 14, 6);  // Viman Nagar -> Lohagaon

        // Node 9: Wagholi
        addRoute(9, 8, 8);   // Wagholi -> Viman Nagar
        addRoute(9, 2, 11);  // Wagholi -> Hadapsar

        // Node 10: Hinjewadi
        addRoute(10, 6, 16); // Hinjewadi -> Kothrud
        addRoute(10, 5, 19); // Hinjewadi -> Swargate
        addRoute(10, 11, 16); // Hinjewadi -> Ma.Na.Pa

        // Node 11: Ma.Na.Pa
        addRoute(11, 7, 3);  // Ma.Na.Pa -> Pune Station
        addRoute(11, 10, 16); // Ma.Na.Pa -> Hinjewadi
        addRoute(11, 5, 3);  // Ma.Na.Pa -> Swargate
        addRoute(11, 12, 17); // Ma.Na.Pa -> Bhosari

        // Node 12: Bhosari
        addRoute(12, 11, 17); // Bhosari -> Ma.Na.Pa
        addRoute(12, 13, 9);  // Bhosari -> Alandi

        // Node 13: Alandi
        addRoute(13, 12, 9);  // Alandi -> Bhosari
        addRoute(13, 7, 13);  // Alandi -> Pune Station
        addRoute(13, 14, 13); // Alandi -> Lohagaon

        // Node 14: Lohagaon
        addRoute(14, 13, 13); // Lohagaon -> Alandi
        addRoute(14, 8, 6);   // Lohagaon -> Viman Nagar
    }


    // Helper to show location IDs on startup
    private void printLocationGuide() {
        System.out.println("\n=== Pune Location IDs ===");
        try {
            ResultSet rs = dbManager.getLocations();
            while (rs.next()) {
                System.out.printf("%d: %s\n",
                        rs.getInt("location_id"),
                        rs.getString("name"));
            }
            System.out.println("=======================");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addLocation(int id, String name, float lat, float lon) {
        // Ensure graph has enough space  
        while (graph.size() <= id) {
            graph.add(new ArrayList<>());
        }
        // Insert into DB  
        dbManager.insertLocation(id, name, lat, lon);
    }

    private void addRoute(int src, int dest, int distance) {
        if (src < 0 || src >= graph.size()) {
            throw new IllegalArgumentException("Invalid source node: " + src);      //optional for error handling
        }
        graph.get(src).add(new Route(dest, distance));
        // Insert into DB  
        dbManager.insertRoute(src, dest, distance);
    }

    public ArrayList<ArrayList<Route>> getGraph() {
        return graph;
    }
}  