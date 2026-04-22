package model;

public class ElectricBus extends BusManager {
    // Specific attribute
    private int batteryCapacity;
    
    // Constructor
    public ElectricBus(String vehicleId, String vehicleName, int capacity, 
                       String fuelType, String currentLocation, String status,
                       String driverName, String busNumber, Route routeAssigned,
                       int batteryCapacity) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.batteryCapacity = batteryCapacity;
    }
    
    // Getter and Setter
    public int getBatteryCapacity() { return batteryCapacity; }
    public void setBatteryCapacity(int batteryCapacity) { this.batteryCapacity = batteryCapacity; }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - Electric");
        System.out.println("Electric bus starting - Silent and eco-friendly!");
    }
    
    @Override
    public double calculateFuelConsumption(double distance) {
        return distance / 8.0;
    }
    
    @Override
    public void performMaintenanceCheck() {
        super.performMaintenanceCheck();
        System.out.println("Checking battery health and charging system...");
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Electric Bus - Battery: " + batteryCapacity + "kWh]";
    }
}