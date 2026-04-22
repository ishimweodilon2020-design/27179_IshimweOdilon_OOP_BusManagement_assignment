package model;

public class Ticket {
    private String ticketId;
    private Passenger passenger;
    private BusManager bus;
    private int seatNumber;
    private double price;
    
    public Ticket() {
        this.ticketId = "Unknown";
        this.passenger = null;
        this.bus = null;
        this.seatNumber = 0;
        this.price = 0;
    }
    
    public Ticket(String ticketId, Passenger passenger, BusManager bus, 
                  int seatNumber, double price) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
        this.price = price;
    }
    
    // Getters
    public String getTicketId() { return ticketId; }
    public Passenger getPassenger() { return passenger; }
    public BusManager getBus() { return bus; }
    public int getSeatNumber() { return seatNumber; }
    public double getPrice() { return price; }
    
    // Setters
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public void setBus(BusManager bus) { this.bus = bus; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
    public void setPrice(double price) { this.price = price; }
    
    // Method to calculate ticket price
    public double calculateTicketPrice(double basePrice) {
        if (bus != null) {
            return bus.calculateFare(basePrice);
        }
        return basePrice;
    }
    
    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + " | Passenger: " + passenger.getName() + 
               " | Bus: " + bus.getBusNumber() + " | Seat: " + seatNumber + 
               " | Price: $" + price;
    }
}