package model;

public class TouristBus extends BusManager {
    // Specific attribute
    private boolean hasTourGuide;
    
    // Constructor
    public TouristBus(String vehicleId, String vehicleName, int capacity, 
                      String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, Route routeAssigned,
                      boolean hasTourGuide) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.hasTourGuide = hasTourGuide;
    }
    
    // Getter and Setter
    public boolean isHasTourGuide() { return hasTourGuide; }
    public void setHasTourGuide(boolean hasTourGuide) { this.hasTourGuide = hasTourGuide; }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - Tourist Service");
        System.out.println("Tourist bus starting - Welcome aboard!");
    }
    
    @Override
    public double calculateFare(double basePrice) {
        return basePrice * 2.0;
    }
    
    @Override
    public String generateVehicleReport() {
        return super.generateVehicleReport() + "\nTour Guide Available: " + hasTourGuide;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Tourist Bus - Tour Guide: " + hasTourGuide + "]";
    }
}