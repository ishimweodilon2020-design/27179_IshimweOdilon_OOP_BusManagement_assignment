package model;

import interfaces.Bookable;
import interfaces.Trackable;

public class BusManager extends Vehicle implements Bookable, Trackable {
    private String driverName;
    private String busNumber;
    private Route routeAssigned;
    private int[] bookedSeats;        // Array for booked seats
    private boolean[] seatAvailability;
    private int bookedSeatCount;       // Track number of booked seats
    
    public BusManager() {
        super();
        this.driverName = "Not Assigned";
        this.busNumber = "Unknown";
        this.routeAssigned = null;
        this.bookedSeats = new int[getCapacity()];
        this.seatAvailability = new boolean[getCapacity()];
        this.bookedSeatCount = 0;
        initializeSeats();
    }
    
    public BusManager(String vehicleId, String vehicleName, int capacity, 
                      String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, Route routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
        this.bookedSeats = new int[capacity];
        this.seatAvailability = new boolean[capacity];
        this.bookedSeatCount = 0;
        initializeSeats();
    }
    
    private void initializeSeats() {
        for (int i = 0; i < seatAvailability.length; i++) {
            seatAvailability[i] = true;
            bookedSeats[i] = -1; // -1 means no seat booked
        }
    }
    
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public Route getRouteAssigned() { return routeAssigned; }
    public void setRouteAssigned(Route routeAssigned) { this.routeAssigned = routeAssigned; }
    public int[] getBookedSeats() { return bookedSeats; }
    public int getBookedSeatCount() { return bookedSeatCount; }
    
    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("Bus " + busNumber + " has started.");
    }
    
    @Override
    public void stopVehicle() {
        setStatus("Stopped");
        System.out.println("Bus " + busNumber + " has stopped.");
    }
    
    @Override
    public double calculateFuelConsumption(double distance) {
        double fuelEfficiency = 5.0;
        return distance / fuelEfficiency;
    }
    
    @Override
    public boolean checkAvailability() {
        return getStatus().equalsIgnoreCase("Available") && getAvailableSeatCount() > 0;
    }
    
    @Override
    public void assignRoute(Route route) {
        this.routeAssigned = route;
        System.out.println("Route assigned to bus " + busNumber);
    }
    
    @Override
    public void updateLocation(String newLocation) {
        setCurrentLocation(newLocation);
        System.out.println("Bus location updated to: " + newLocation);
    }
    
    @Override
    public void performMaintenanceCheck() {
        System.out.println("Performing maintenance check on bus " + busNumber);
        setStatus("Under Maintenance");
    }
    
    @Override
    public String generateVehicleReport() {
        return "Bus Number: " + busNumber + "\nDriver: " + driverName + 
               "\nCapacity: " + getCapacity() + "\nBooked Seats: " + bookedSeatCount +
               "\nAvailable Seats: " + getAvailableSeatCount() +
               "\nLocation: " + getCurrentLocation() + "\nStatus: " + getStatus();
    }
    
    @Override
    public boolean bookSeat(int seatNumber) {
        if (seatNumber < 1 || seatNumber > getCapacity()) {
            System.out.println("Invalid seat number!");
            return false;
        }
        
        if (seatAvailability[seatNumber - 1]) {
            seatAvailability[seatNumber - 1] = false;
            bookedSeats[bookedSeatCount] = seatNumber;
            bookedSeatCount++;
            System.out.println("Seat " + seatNumber + " booked successfully!");
            return true;
        } else {
            System.out.println("Seat " + seatNumber + " is already booked!");
            return false;
        }
    }
    
    @Override
    public boolean cancelBooking(int seatNumber) {
        if (seatNumber < 1 || seatNumber > getCapacity()) {
            System.out.println("Invalid seat number!");
            return false;
        }
        
        if (!seatAvailability[seatNumber - 1]) {
            seatAvailability[seatNumber - 1] = true;
            // Remove from bookedSeats array
            for (int i = 0; i < bookedSeatCount; i++) {
                if (bookedSeats[i] == seatNumber) {
                    for (int j = i; j < bookedSeatCount - 1; j++) {
                        bookedSeats[j] = bookedSeats[j + 1];
                    }
                    bookedSeats[bookedSeatCount - 1] = -1;
                    bookedSeatCount--;
                    break;
                }
            }
            System.out.println("Booking cancelled for seat " + seatNumber);
            return true;
        } else {
            System.out.println("Seat " + seatNumber + " is not booked!");
            return false;
        }
    }
    
    @Override
    public double calculateFare(double basePrice) {
        return basePrice;
    }
    
    @Override
    public String trackLocation() {
        return "Bus " + busNumber + " is at: " + getCurrentLocation();
    }
    
    @Override
    public void updateStatus(String newStatus) {
        setStatus(newStatus);
        System.out.println("Bus status updated to: " + newStatus);
    }
    
    public int getAvailableSeatCount() {
        int count = 0;
        for (boolean available : seatAvailability) {
            if (available) count++;
        }
        return count;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Driver: " + driverName + ", Bus Number: " + busNumber;
    }
}