package model;

public class Passenger {
    private String passengerId;
    private String name;
    private String phoneNumber;
    private String email;
    
    public Passenger() {
        this.passengerId = "Unknown";
        this.name = "Unknown";
        this.phoneNumber = "Unknown";
        this.email = "Unknown";
    }
    
    public Passenger(String passengerId, String name, String phoneNumber, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
    
    // Getters
    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    
    // Setters
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }
    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return "Passenger ID: " + passengerId + " | Name: " + name + 
               " | Phone: " + phoneNumber + " | Email: " + email;
    }
}