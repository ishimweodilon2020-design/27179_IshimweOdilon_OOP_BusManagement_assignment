package model;

import java.util.Date;

public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Ticket ticket;
    private Date bookingDate;
    private String status;
    
    public Booking() {
        this.bookingId = "Unknown";
        this.passenger = null;
        this.ticket = null;
        this.bookingDate = new Date();
        this.status = "Pending";
    }
    
    public Booking(String bookingId, Passenger passenger, Ticket ticket, 
                   Date bookingDate, String status) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.ticket = ticket;
        this.bookingDate = bookingDate;
        this.status = status;
    }
    
    // Getters
    public String getBookingId() { return bookingId; }
    public Passenger getPassenger() { return passenger; }
    public Ticket getTicket() { return ticket; }
    public Date getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
    
    // Setters
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    public void setStatus(String status) { this.status = status; }
    
    // Method to confirm/cancel booking
    public void confirmBooking() {
        this.status = "Confirmed";
        System.out.println("Booking " + bookingId + " confirmed!");
    }
    
    public void cancelBooking() {
        this.status = "Cancelled";
        if (ticket != null && ticket.getBus() != null) {
            ticket.getBus().cancelBooking(ticket.getSeatNumber());
        }
        System.out.println("Booking " + bookingId + " cancelled!");
    }
    
    @Override
    public String toString() {
        return "Booking ID: " + bookingId + " | Passenger: " + passenger.getName() + 
               " | Status: " + status + " | Date: " + bookingDate;
    }
}