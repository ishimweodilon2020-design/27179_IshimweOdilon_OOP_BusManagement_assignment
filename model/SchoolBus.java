package model;

public class SchoolBus extends BusManager {
    // Specific attribute
    private String schoolName;
    
    // Constructor
    public SchoolBus(String vehicleId, String vehicleName, int capacity, 
                     String fuelType, String currentLocation, String status,
                     String driverName, String busNumber, Route routeAssigned,
                     String schoolName) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
              driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }
    
    // Getter and Setter
    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }
    
    // Override 3 methods
    @Override
    public void startVehicle() {
        setStatus("Running - School Service");
        System.out.println("School bus starting - Safety check complete!");
    }
    
    @Override
    public void stopVehicle() {
        setStatus("Stopped - School Dropoff");
        System.out.println("School bus stopped - Students can exit safely.");
    }
    
    @Override
    public double calculateFuelConsumption(double distance) {
        return super.calculateFuelConsumption(distance) * 0.9;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [School Bus - " + schoolName + "]";
    }
}