package model;

import java.util.Date;

public class Maintenance {
    private String maintenanceId;
    private Vehicle vehicle;
    private Date maintenanceDate;
    private String description;
    
    public Maintenance() {
        this.maintenanceId = "Unknown";
        this.vehicle = null;
        this.maintenanceDate = null;
        this.description = "Unknown";
    }
    
    public Maintenance(String maintenanceId, Vehicle vehicle, Date maintenanceDate, String description) {
        this.maintenanceId = maintenanceId;
        this.vehicle = vehicle;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
    }
    
    // Getters
    public String getMaintenanceId() { return maintenanceId; }
    public Vehicle getVehicle() { return vehicle; }
    public Date getMaintenanceDate() { return maintenanceDate; }
    public String getDescription() { return description; }
    
    // Setters
    public void setMaintenanceId(String maintenanceId) { this.maintenanceId = maintenanceId; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public void setMaintenanceDate(Date maintenanceDate) { this.maintenanceDate = maintenanceDate; }
    public void setDescription(String description) { this.description = description; }
    
    // Method to schedule maintenance
    public void scheduleMaintenance(Date date) {
        this.maintenanceDate = date;
        System.out.println("Maintenance scheduled for " + date);
        if (vehicle != null) {
            vehicle.performMaintenanceCheck();
        }
    }
    
    @Override
    public String toString() {
        return "Maintenance ID: " + maintenanceId + " | Vehicle: " + vehicle.getVehicleId() + 
               " | Date: " + maintenanceDate + " | Description: " + description;
    }
}