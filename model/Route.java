package model;

public class Route {
    private String routeId;
    private String startLocation;
    private String destination;
    private double distance;
    private double estimatedTime;
    
    public Route() {
        this.routeId = "Unknown";
        this.startLocation = "Unknown";
        this.destination = "Unknown";
        this.distance = 0;
        this.estimatedTime = 0;
    }
    
    public Route(String routeId, String startLocation, String destination, 
                 double distance, double estimatedTime) {
        this.routeId = routeId;
        this.startLocation = startLocation;
        this.destination = destination;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
    }
    
    // Getters
    public String getRouteId() { return routeId; }
    public String getStartLocation() { return startLocation; }
    public String getDestination() { return destination; }
    public double getDistance() { return distance; }
    public double getEstimatedTime() { return estimatedTime; }
    
    // Setters
    public void setRouteId(String routeId) { this.routeId = routeId; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDistance(double distance) { this.distance = distance; }
    public void setEstimatedTime(double estimatedTime) { this.estimatedTime = estimatedTime; }
    
    @Override
    public String toString() {
        return "Route ID: " + routeId + " | From: " + startLocation + 
               " To: " + destination + " | Distance: " + distance + " km | Time: " + estimatedTime + " hrs";
    }
}