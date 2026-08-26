package Dijkstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    public static int[] dijkstra(int v, int src, ArrayList<ArrayList<Route>> graph, int[] parent) {
        PriorityQueue<Route> pq = new PriorityQueue<>((x, y) -> x.distance - y.distance);  // Min-heap by distance

        int[] dist = new int[v];  // Shortest distances  //o-indexed
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);  // Initialize parent array

        dist[src] = 0;
        pq.add(new Route(src, 0));  // Start node with distance 0

        while (!pq.isEmpty()) {
            Route current = pq.poll();
            int node = current.dest_node;
            int currentDist = current.distance;

            for (Route neighbor : graph.get(node)) {
                int newDist = currentDist + neighbor.distance;
                if (newDist < dist[neighbor.dest_node]) {
                    dist[neighbor.dest_node] = newDist;
                    parent[neighbor.dest_node] = node;  // Track path
                    pq.add(new Route(neighbor.dest_node, newDist));
                }
            }
        }
        return dist;
    }

    // Get path from source to target using parent array
    public static List<Integer> getPath(int target, int[] parent) {
        List<Integer> path = new ArrayList<>();
        if (parent[target] == -1) return path;  // Unreachable

        // Backtrack from target to source
        int current = target;
        while (current != -1) {
            path.add(current);
            current = parent[current];
        }
        Collections.reverse(path);
        return path;
    }

    // Calculate total travel time for a path
    public static int calculateTravelTime(List<Integer> path, ArrayList<ArrayList<Route>> graph) {
        int totalTime = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            int src = path.get(i);
            int dest = path.get(i + 1);
            for (Route route : graph.get(src)) {
                if (route.dest_node == dest) {
                    totalTime += route.travel_time;
                    break;
                }
            }
        }
        return totalTime;
    }
}