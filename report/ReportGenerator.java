package report;

import model.*;
import java.util.*;

public class ReportGenerator {
    
    // Generate daily bookings report
    public static void generateDailyBookingsReport(List<Booking> bookings, Date date) {
        System.out.println("\n========== DAILY BOOKINGS REPORT ==========");
        System.out.println("Date: " + date);
        System.out.println("Total Bookings: " + bookings.size());
        System.out.println("-------------------------------------------");
        
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
        System.out.println("===========================================\n");
    }
    
    // Generate revenue report
    public static void generateRevenueReport(List<Payment> payments) {
        double totalRevenue = 0;
        System.out.println("\n========== REVENUE REPORT ==========");
        
        for (Payment payment : payments) {
            if (payment.getPaymentStatus().equals("Completed")) {
                totalRevenue += payment.getAmount();
            }
        }
        
        System.out.println("Total Revenue: $" + totalRevenue);
        System.out.println("Number of Transactions: " + payments.size());
        System.out.println("=====================================\n");
    }
    
    // Generate bus usage report
    public static void generateBusUsageReport(List<BusManager> buses) {
        System.out.println("\n========== BUS USAGE REPORT ==========");
        
        for (BusManager bus : buses) {
            System.out.println("Bus Number: " + bus.getBusNumber());
            System.out.println("  Total Capacity: " + bus.getCapacity());
            System.out.println("  Booked Seats: " + bus.getBookedSeats().length);
            System.out.println("  Available Seats: " + bus.getAvailableSeatCount());
            System.out.println("  Utilization: " + 
                (bus.getBookedSeats().length * 100 / bus.getCapacity()) + "%");
            System.out.println("-----------------------------------");
        }
        System.out.println("=====================================\n");
    }
    
    // Generate passenger statistics report
    public static void generatePassengerStatistics(List<Passenger> passengers) {
        System.out.println("\n========== PASSENGER STATISTICS ==========");
        System.out.println("Total Passengers: " + passengers.size());
        System.out.println("-------------------------------------------");
        
        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }
        System.out.println("===========================================\n");
    }
}