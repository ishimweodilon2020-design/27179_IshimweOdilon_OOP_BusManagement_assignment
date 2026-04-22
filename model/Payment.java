package model;

public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    
    public Payment() {
        this.paymentId = "Unknown";
        this.amount = 0;
        this.paymentMethod = "Unknown";
        this.paymentStatus = "Pending";
    }
    
    public Payment(String paymentId, double amount, String paymentMethod, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }
    
    // Getters
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    
    // Setters
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    // Method to process payment
    public boolean processPayment() {
        System.out.println("Processing payment of $" + amount + " via " + paymentMethod);
        
        if (amount > 0 && (paymentMethod.equals("Credit Card") || 
                           paymentMethod.equals("Debit Card") || 
                           paymentMethod.equals("Cash"))) {
            paymentStatus = "Completed";
            System.out.println("Payment successful!");
            return true;
        } else {
            paymentStatus = "Failed";
            System.out.println("Payment failed!");
            return false;
        }
    }
    
    @Override
    public String toString() {
        return "Payment ID: " + paymentId + " | Amount: $" + amount + 
               " | Method: " + paymentMethod + " | Status: " + paymentStatus;
    }
}