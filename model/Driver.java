package model;

public class Driver {
    private String driverId;
    private String name;
    private String licenseNumber;
    private int experienceYears;
    
    public Driver() {
        this.driverId = "Unknown";
        this.name = "Unknown";
        this.licenseNumber = "Unknown";
        this.experienceYears = 0;
    }
    
    public Driver(String driverId, String name, String licenseNumber, int experienceYears) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }
    
    // Getters
    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public int getExperienceYears() { return experienceYears; }
    
    // Setters
    public void setDriverId(String driverId) { this.driverId = driverId; }
    public void setName(String name) { this.name = name; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    
    @Override
    public String toString() {
        return "Driver ID: " + driverId + " | Name: " + name + 
               " | License: " + licenseNumber + " | Experience: " + experienceYears + " years";
    }
}