package model;

public class CityBus extends BusManager {
    // Specific attribute
    private boolean hasStandingPassengers;
    
    // Constructor
    public CityBus(String vehicleId, String vehicleName, int capacity, 
                   String fuelType, String currentLocation, String status,
                   String driverName, String busNumber, Route routeAssigned,
                   boolean hasStandingPassengers) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.hasStandingPassengers = hasStandingPassengers;
    }
    
    // Getter and Setter
    public boolean isHasStandingPassengers() { return hasStandingPassengers; }
    public void setHasStandingPassengers(boolean hasStandingPassengers) {
        this.hasStandingPassengers = hasStandingPassengers;
    }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - City Service");
        System.out.println("City bus starting with frequent stops...");
    }
    
    @Override
    public double calculateFuelConsumption(double distance) {
        return super.calculateFuelConsumption(distance) * 1.2;
    }
    
    @Override
    public double calculateFare(double basePrice) {
        return basePrice * 0.8;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [City Bus - Standing Allowed: " + hasStandingPassengers + "]";
    }
}