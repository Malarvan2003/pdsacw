
package com.mycompany.blooddonor;
import java.util.*;

public class LocationGraph {
    private Map<String, List<LocationEdge>> adjacencyList;
    
    public LocationGraph() {
        adjacencyList = new HashMap<>();
    }
    
    public void addLocation(String location) {
        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }
    
    public void addConnection(String location1, String location2, int distance) {
        adjacencyList.get(location1).add(new LocationEdge(location2, distance));
        adjacencyList.get(location2).add(new LocationEdge(location1, distance));
    }
    
    public Map<String, Integer> findNearestDonors(String startLocation) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<LocationNode> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));
        
        // Initialize distances
        for (String location : adjacencyList.keySet()) {
            distances.put(location, Integer.MAX_VALUE);
        }
        distances.put(startLocation, 0);
        priorityQueue.add(new LocationNode(startLocation, 0));
        
        // Dijkstra's algorithm
        while (!priorityQueue.isEmpty()) {
            LocationNode currentNode = priorityQueue.poll();
            String currentLocation = currentNode.location;
            
            for (LocationEdge edge : adjacencyList.get(currentLocation)) {
                String neighbor = edge.target;
                int newDistance = distances.get(currentLocation) + edge.distance;
                
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    priorityQueue.add(new LocationNode(neighbor, newDistance));
                }
            }
        }
        
        return distances;
    }
    
    private static class LocationEdge {
        String target;
        int distance;
        
        LocationEdge(String target, int distance) {
            this.target = target;
            this.distance = distance;
        }
    }
    
    private static class LocationNode {
        String location;
        int distance;
        
        LocationNode(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }
    }
}