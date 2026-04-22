package model;

public class ExpressBus extends BusManager {
    // Specific attribute
    private boolean hasRestroom;
    
    // Constructor
    public ExpressBus(String vehicleId, String vehicleName, int capacity, 
                      String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, Route routeAssigned,
                      boolean hasRestroom) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.hasRestroom = hasRestroom;
    }
    
    // Getter and Setter
    public boolean isHasRestroom() { return hasRestroom; }
    public void setHasRestroom(boolean hasRestroom) { this.hasRestroom = hasRestroom; }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - Express Service");
        System.out.println("Express bus starting with limited stops...");
    }
    
    @Override
    public double calculateFare(double basePrice) {
        return basePrice * 1.5;
    }
    
    @Override
    public String generateVehicleReport() {
        return super.generateVehicleReport() + "\nHas Restroom: " + hasRestroom;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Express Bus - Restroom: " + hasRestroom + "]";
    }
}