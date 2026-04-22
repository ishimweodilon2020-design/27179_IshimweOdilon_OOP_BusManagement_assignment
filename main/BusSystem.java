package main;

import model.*;
import factory.BusFactory;
import validator.InputValidator;
import java.util.Date;
import java.util.Scanner;

public class BusSystem {
    private static Scanner scanner = new Scanner(System.in);
    
    // Arrays to store data (max 100 items each)
    private static BusManager[] buses = new BusManager[100];
    private static int busCount = 0;
    
    private static Passenger[] passengers = new Passenger[100];
    private static int passengerCount = 0;
    
    private static Route[] routes = new Route[100];
    private static int routeCount = 0;
    
    private static Ticket[] tickets = new Ticket[100];
    private static int ticketCount = 0;
    
    private static Booking[] bookings = new Booking[100];
    private static int bookingCount = 0;
    
    private static Payment[] payments = new Payment[100];
    private static int paymentCount = 0;
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   WELCOME TO BUS MANAGEMENT SYSTEM");
        System.out.println("==========================================");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getValidIntInput("Enter your choice: ", 1, 7);
            
            switch (choice) {
                case 1:
                    createBus();
                    break;
                case 2:
                    createPassenger();
                    break;
                case 3:
                    createRoute();
                    break;
                case 4:
                    createBooking();
                    break;
                case 5:
                    processPayment();
                    break;
                case 6:
                    displayReports();
                    break;
                case 7:
                    System.out.println("Thank you for using Bus Management System!");
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create New Bus");
        System.out.println("2. Register Passenger");
        System.out.println("3. Create Route");
        System.out.println("4. Create Booking");
        System.out.println("5. Process Payment");
        System.out.println("6. View Reports");
        System.out.println("7. Exit");
        System.out.println("================================");
    }
    
    private static void createBus() {
        System.out.println("\n--- CREATE NEW BUS ---");
        
        if (busCount >= 100) {
            System.out.println("Cannot add more buses. Maximum limit reached!");
            return;
        }
        
        String busType;
        do {
            System.out.print("Enter Bus Type (CityBus/ExpressBus/LuxuryBus/SchoolBus/TouristBus/ElectricBus): ");
            busType = scanner.nextLine();
            if (!InputValidator.isValidBusType(busType)) {
                System.out.println(InputValidator.getErrorMessage("Bus Type", "invalid"));
            }
        } while (!InputValidator.isValidBusType(busType));
        
        String vehicleId;
        do {
            System.out.print("Enter Vehicle ID: ");
            vehicleId = scanner.nextLine();
            if (!InputValidator.isValidId(vehicleId)) {
                System.out.println(InputValidator.getErrorMessage("Vehicle ID", "invalid format"));
            }
        } while (!InputValidator.isValidId(vehicleId));
        
        String vehicleName;
        do {
            System.out.print("Enter Vehicle Name: ");
            vehicleName = scanner.nextLine();
            if (InputValidator.isEmpty(vehicleName)) {
                System.out.println(InputValidator.getErrorMessage("Vehicle Name", "empty"));
            }
        } while (InputValidator.isEmpty(vehicleName));
        
        int capacity = getValidIntInput("Enter Capacity: ", 1, 100);
        
        String fuelType;
        do {
            System.out.print("Enter Fuel Type: ");
            fuelType = scanner.nextLine();
            if (InputValidator.isEmpty(fuelType)) {
                System.out.println(InputValidator.getErrorMessage("Fuel Type", "empty"));
            }
        } while (InputValidator.isEmpty(fuelType));
        
        String location;
        do {
            System.out.print("Enter Current Location: ");
            location = scanner.nextLine();
            if (InputValidator.isEmpty(location)) {
                System.out.println(InputValidator.getErrorMessage("Location", "empty"));
            }
        } while (InputValidator.isEmpty(location));
        
        String driverName;
        do {
            System.out.print("Enter Driver Name: ");
            driverName = scanner.nextLine();
            if (InputValidator.isEmpty(driverName)) {
                System.out.println(InputValidator.getErrorMessage("Driver Name", "empty"));
            }
        } while (InputValidator.isEmpty(driverName));
        
        String busNumber;
        do {
            System.out.print("Enter Bus Number: ");
            busNumber = scanner.nextLine();
            if (InputValidator.isEmpty(busNumber)) {
                System.out.println(InputValidator.getErrorMessage("Bus Number", "empty"));
            }
        } while (InputValidator.isEmpty(busNumber));
        
        if (routeCount == 0) {
            System.out.println("No routes available. Please create a route first.");
            return;
        }
        
        System.out.println("\nAvailable Routes:");
        for (int i = 0; i < routeCount; i++) {
            System.out.println((i + 1) + ". " + routes[i]);
        }
        int routeChoice = getValidIntInput("Select Route: ", 1, routeCount);
        Route selectedRoute = routes[routeChoice - 1];
        
        BusManager newBus = null;
        
        switch (busType.toLowerCase()) {
            case "citybus":
                boolean standing = getValidBooleanInput("Allow standing passengers? (true/false): ");
                newBus = new CityBus(vehicleId, vehicleName, capacity, fuelType, 
                                    location, "Available", driverName, busNumber, 
                                    selectedRoute, standing);
                break;
                
            case "expressbus":
                boolean restroom = getValidBooleanInput("Has restroom? (true/false): ");
                newBus = new ExpressBus(vehicleId, vehicleName, capacity, fuelType, 
                                       location, "Available", driverName, busNumber, 
                                       selectedRoute, restroom);
                break;
                
            case "luxurybus":
                boolean wifi = getValidBooleanInput("Has WiFi? (true/false): ");
                newBus = new LuxuryBus(vehicleId, vehicleName, capacity, fuelType, 
                                      location, "Available", driverName, busNumber, 
                                      selectedRoute, wifi);
                break;
                
            case "schoolbus":
                String schoolName;
                do {
                    System.out.print("Enter School Name: ");
                    schoolName = scanner.nextLine();
                    if (InputValidator.isEmpty(schoolName)) {
                        System.out.println(InputValidator.getErrorMessage("School Name", "empty"));
                    }
                } while (InputValidator.isEmpty(schoolName));
                newBus = new SchoolBus(vehicleId, vehicleName, capacity, fuelType, 
                                      location, "Available", driverName, busNumber, 
                                      selectedRoute, schoolName);
                break;
                
            case "touristbus":
                boolean tourGuide = getValidBooleanInput("Has tour guide? (true/false): ");
                newBus = new TouristBus(vehicleId, vehicleName, capacity, fuelType, 
                                       location, "Available", driverName, busNumber, 
                                       selectedRoute, tourGuide);
                break;
                
            case "electricbus":
                int battery = getValidIntInput("Enter Battery Capacity (kWh): ", 100, 500);
                newBus = new ElectricBus(vehicleId, vehicleName, capacity, fuelType, 
                                        location, "Available", driverName, busNumber, 
                                        selectedRoute, battery);
                break;
        }
        
        if (newBus != null) {
            buses[busCount] = newBus;
            busCount++;
            System.out.println("\n✓ Bus created successfully!");
            System.out.println(newBus.generateVehicleReport());
        }
    }
    
    private static void createPassenger() {
        System.out.println("\n--- REGISTER PASSENGER ---");
        
        if (passengerCount >= 100) {
            System.out.println("Cannot add more passengers. Maximum limit reached!");
            return;
        }
        
        String passengerId;
        do {
            System.out.print("Enter Passenger ID: ");
            passengerId = scanner.nextLine();
            if (!InputValidator.isValidId(passengerId)) {
                System.out.println(InputValidator.getErrorMessage("Passenger ID", "invalid format"));
            }
        } while (!InputValidator.isValidId(passengerId));
        
        String name;
        do {
            System.out.print("Enter Name: ");
            name = scanner.nextLine();
            if (InputValidator.isEmpty(name)) {
                System.out.println(InputValidator.getErrorMessage("Name", "empty"));
            }
        } while (InputValidator.isEmpty(name));
        
        String phone;
        do {
            System.out.print("Enter Phone Number: ");
            phone = scanner.nextLine();
            if (!InputValidator.isValidPhoneNumber(phone)) {
                System.out.println(InputValidator.getErrorMessage("Phone Number", "invalid format"));
            }
        } while (!InputValidator.isValidPhoneNumber(phone));
        
        String email;
        do {
            System.out.print("Enter Email: ");
            email = scanner.nextLine();
            if (!InputValidator.isValidEmail(email)) {
                System.out.println(InputValidator.getErrorMessage("Email", "invalid format"));
            }
        } while (!InputValidator.isValidEmail(email));
        
        Passenger passenger = new Passenger(passengerId, name, phone, email);
        passengers[passengerCount] = passenger;
        passengerCount++;
        System.out.println("\n✓ Passenger registered successfully!");
        System.out.println(passenger);
    }
    
    private static void createRoute() {
        System.out.println("\n--- CREATE ROUTE ---");
        
        if (routeCount >= 100) {
            System.out.println("Cannot add more routes. Maximum limit reached!");
            return;
        }
        
        String routeId;
        do {
            System.out.print("Enter Route ID: ");
            routeId = scanner.nextLine();
            if (!InputValidator.isValidId(routeId)) {
                System.out.println(InputValidator.getErrorMessage("Route ID", "invalid format"));
            }
        } while (!InputValidator.isValidId(routeId));
        
        String startLocation;
        do {
            System.out.print("Enter Start Location: ");
            startLocation = scanner.nextLine();
            if (InputValidator.isEmpty(startLocation)) {
                System.out.println(InputValidator.getErrorMessage("Start Location", "empty"));
            }
        } while (InputValidator.isEmpty(startLocation));
        
        String destination;
        do {
            System.out.print("Enter Destination: ");
            destination = scanner.nextLine();
            if (InputValidator.isEmpty(destination)) {
                System.out.println(InputValidator.getErrorMessage("Destination", "empty"));
            }
        } while (InputValidator.isEmpty(destination));
        
        double distance = getValidDoubleInput("Enter Distance (km): ", 1, 10000);
        double estimatedTime = getValidDoubleInput("Enter Estimated Time (hours): ", 0.5, 48);
        
        Route route = new Route(routeId, startLocation, destination, distance, estimatedTime);
        routes[routeCount] = route;
        routeCount++;
        System.out.println("\n✓ Route created successfully!");
        System.out.println(route);
    }
    
    private static void createBooking() {
        System.out.println("\n--- CREATE BOOKING ---");
        
        if (passengerCount == 0) {
            System.out.println("No passengers registered. Please register a passenger first.");
            return;
        }
        
        if (busCount == 0) {
            System.out.println("No buses available. Please create a bus first.");
            return;
        }
        
        System.out.println("\nSelect Passenger:");
        for (int i = 0; i < passengerCount; i++) {
            System.out.println((i + 1) + ". " + passengers[i]);
        }
        int passengerChoice = getValidIntInput("Choose passenger: ", 1, passengerCount);
        Passenger selectedPassenger = passengers[passengerChoice - 1];
        
        System.out.println("\nSelect Bus:");
        for (int i = 0; i < busCount; i++) {
            System.out.println((i + 1) + ". " + buses[i].getBusNumber() + 
                             " - Available Seats: " + buses[i].getAvailableSeatCount());
        }
        int busChoice = getValidIntInput("Choose bus: ", 1, busCount);
        BusManager selectedBus = buses[busChoice - 1];
        
        if (!selectedBus.checkAvailability()) {
            System.out.println("Bus is not available for booking!");
            return;
        }
        
        System.out.println("Available seats: " + selectedBus.getAvailableSeatCount());
        int seatNumber = getValidIntInput("Enter seat number (1-" + selectedBus.getCapacity() + "): ", 
                                         1, selectedBus.getCapacity());
        
        if (!selectedBus.bookSeat(seatNumber)) {
            System.out.println("Failed to book seat!");
            return;
        }
        
        double basePrice = 100.0;
        double finalPrice = selectedBus.calculateFare(basePrice);
        
        String ticketId = "TICKET" + System.currentTimeMillis();
        Ticket ticket = new Ticket(ticketId, selectedPassenger, selectedBus, seatNumber, finalPrice);
        tickets[ticketCount] = ticket;
        ticketCount++;
        
        String bookingId = "BOOK" + System.currentTimeMillis();
        Booking booking = new Booking(bookingId, selectedPassenger, ticket, new Date(), "Confirmed");
        bookings[bookingCount] = booking;
        bookingCount++;
        booking.confirmBooking();
        
        System.out.println("\n✓ Booking created successfully!");
        System.out.println("Ticket Details: " + ticket);
        System.out.println("Booking Details: " + booking);
        
        System.out.print("\nWould you like to process payment now? (yes/no): ");
        String processPayment = scanner.nextLine();
        if (processPayment.equalsIgnoreCase("yes")) {
            processPaymentForBooking(booking, finalPrice);
        }
    }
    
    private static void processPaymentForBooking(Booking booking, double amount) {
        if (paymentCount >= 100) {
            System.out.println("Cannot process more payments. Maximum limit reached!");
            return;
        }
        
        String paymentId = "PAY" + System.currentTimeMillis();
        
        System.out.println("\nPayment Methods: Credit Card, Debit Card, Cash");
        String method;
        do {
            System.out.print("Select payment method: ");
            method = scanner.nextLine();
            if (!method.equalsIgnoreCase("Credit Card") && 
                !method.equalsIgnoreCase("Debit Card") && 
                !method.equalsIgnoreCase("Cash")) {
                System.out.println("Invalid payment method!");
            }
        } while (!method.equalsIgnoreCase("Credit Card") && 
                 !method.equalsIgnoreCase("Debit Card") && 
                 !method.equalsIgnoreCase("Cash"));
        
        Payment payment = new Payment(paymentId, amount, method, "Pending");
        if (payment.processPayment()) {
            payments[paymentCount] = payment;
            paymentCount++;
            System.out.println("\n✓ Payment processed successfully!");
            System.out.println(payment);
        } else {
            System.out.println("\n✗ Payment failed!");
        }
    }
    
    private static void processPayment() {
        System.out.println("\n--- PROCESS PAYMENT ---");
        
        if (bookingCount == 0) {
            System.out.println("No bookings available. Please create a booking first.");
            return;
        }
        
        System.out.println("Bookings:");
        for (int i = 0; i < bookingCount; i++) {
            Booking b = bookings[i];
            System.out.println((i + 1) + ". " + b);
        }
        
        int choice = getValidIntInput("Select booking for payment: ", 1, bookingCount);
        Booking selectedBooking = bookings[choice - 1];
        
        if (selectedBooking.getTicket() != null) {
            processPaymentForBooking(selectedBooking, selectedBooking.getTicket().getPrice());
        } else {
            System.out.println("Invalid booking!");
        }
    }
    
    private static void displayReports() {
        System.out.println("\n--- REPORTS ---");
        System.out.println("1. Daily Bookings Report");
        System.out.println("2. Revenue Report");
        System.out.println("3. Bus Usage Report");
        System.out.println("4. Passenger Statistics");
        System.out.print("Choose report: ");
        
        int choice = getValidIntInput("", 1, 4);
        
        switch (choice) {
            case 1:
                // Daily Bookings Report
                System.out.println("\n========== DAILY BOOKINGS REPORT ==========");
                System.out.println("Date: " + new Date());
                System.out.println("Total Bookings: " + bookingCount);
                System.out.println("-------------------------------------------");
                if (bookingCount == 0) {
                    System.out.println("No bookings found.");
                } else {
                    for (int i = 0; i < bookingCount; i++) {
                        if (bookings[i] != null) {
                            System.out.println(bookings[i]);
                        }
                    }
                }
                System.out.println("===========================================\n");
                break;
                
            case 2:
                // Revenue Report
                double totalRevenue = 0;
                int completedPayments = 0;
                System.out.println("\n========== REVENUE REPORT ==========");
                if (paymentCount == 0) {
                    System.out.println("No payments processed yet.");
                } else {
                    for (int i = 0; i < paymentCount; i++) {
                        if (payments[i] != null && payments[i].getPaymentStatus().equals("Completed")) {
                            totalRevenue += payments[i].getAmount();
                            completedPayments++;
                        }
                    }
                }
                System.out.println("Total Revenue: $" + totalRevenue);
                System.out.println("Successful Payments: " + completedPayments);
                System.out.println("Total Payments: " + paymentCount);
                System.out.println("=====================================\n");
                break;
                
            case 3:
                // Bus Usage Report
                System.out.println("\n========== BUS USAGE REPORT ==========");
                if (busCount == 0) {
                    System.out.println("No buses available.");
                } else {
                    for (int i = 0; i < busCount; i++) {
                        if (buses[i] != null) {
                            BusManager bus = buses[i];
                            System.out.println("Bus Number: " + bus.getBusNumber());
                            System.out.println("  Type: " + bus.getClass().getSimpleName());
                            System.out.println("  Total Capacity: " + bus.getCapacity());
                            System.out.println("  Booked Seats: " + bus.getBookedSeatCount());
                            System.out.println("  Available Seats: " + bus.getAvailableSeatCount());
                            int utilization = (bus.getBookedSeatCount() * 100 / bus.getCapacity());
                            System.out.println("  Utilization: " + utilization + "%");
                            System.out.println("-----------------------------------");
                        }
                    }
                }
                System.out.println("=====================================\n");
                break;
                
            case 4:
                // Passenger Statistics
                System.out.println("\n========== PASSENGER STATISTICS ==========");
                System.out.println("Total Passengers: " + passengerCount);
                System.out.println("-------------------------------------------");
                if (passengerCount == 0) {
                    System.out.println("No passengers registered.");
                } else {
                    for (int i = 0; i < passengerCount; i++) {
                        if (passengers[i] != null) {
                            System.out.println((i + 1) + ". " + passengers[i]);
                        }
                    }
                }
                System.out.println("===========================================\n");
                break;
        }
    }
    
    private static int getValidIntInput(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static double getValidDoubleInput(String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static boolean getValidBooleanInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("true")) {
                return true;
            } else if (input.equalsIgnoreCase("false")) {
                return false;
            } else {
                System.out.println("Please enter 'true' or 'false'");
            }
        }
    }
}