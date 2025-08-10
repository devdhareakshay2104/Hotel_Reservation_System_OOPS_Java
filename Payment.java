import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int reservationId;
    private String paymentMethod;
    private LocalDateTime paymentDate;
    private double amount;
    private String status; // PENDING, COMPLETED, FAILED, REFUNDED
    
    // Constructor
    public Payment(int paymentId, int reservationId, String paymentMethod, double amount) {
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentDate = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public int getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }
    
    public int getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    // Methods
    public void processPayment() {
        // Simulate payment processing
        System.out.println("Processing payment of $" + amount + " via " + paymentMethod + "...");
        
        // Simulate some processing time
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Simulate successful payment (90% success rate)
        if (Math.random() > 0.1) {
            status = "COMPLETED";
            System.out.println("Payment processed successfully! Status: " + status);
        } else {
            status = "FAILED";
            System.out.println("Payment failed! Please try again.");
        }
    }
    
    public void refundPayment() {
        if (status.equals("COMPLETED")) {
            status = "REFUNDED";
            System.out.println("Payment refunded successfully! Refund amount: $" + amount);
        } else {
            System.out.println("Cannot refund payment. Current status: " + status);
        }
    }
    
    public void displayPaymentDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Amount: $" + amount);
        System.out.println("Status: " + status);
        System.out.println("------------------------");
    }
} 