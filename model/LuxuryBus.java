package model;

public class LuxuryBus extends BusManager {
    // Specific attribute
    private boolean hasWiFi;
    
    // Constructor
    public LuxuryBus(String vehicleId, String vehicleName, int capacity, 
                     String fuelType, String currentLocation, String status,
                     String driverName, String busNumber, Route routeAssigned,
                     boolean hasWiFi) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.hasWiFi = hasWiFi;
    }
    
    // Getter and Setter
    public boolean isHasWiFi() { return hasWiFi; }
    public void setHasWiFi(boolean hasWiFi) { this.hasWiFi = hasWiFi; }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - Luxury Service");
        System.out.println("Luxury bus starting with premium amenities...");
    }
    
    @Override
    public double calculateFare(double basePrice) {
        return basePrice * 2.5;
    }
    
    @Override
    public void performMaintenanceCheck() {
        super.performMaintenanceCheck();
        System.out.println("Checking WiFi and luxury features...");
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Luxury Bus - WiFi: " + hasWiFi + "]";
    }
}