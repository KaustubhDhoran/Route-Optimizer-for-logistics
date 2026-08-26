package Dijkstra;

public class Route {
    int dest_node;         // Destination node ID
    int distance;          // Edge weight (primary)
    int travel_time;       // Auto-calculated (distance * 1.5)

    public Route(int dest_node, int distance) {
        this.dest_node = dest_node;
        this.distance = distance;
        this.travel_time = (int) (distance * 1.5);  // Auto-compute
    }

    // Getters (optional)
    public int getDestNode() { return dest_node; }
    public int getDistance() { return distance; }
    public int getTravelTime() { return travel_time; }
}