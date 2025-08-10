import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private int reservationId;
    private int roomId;
    private int customerId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;
    
    // Constructor
    public Reservation(int reservationId, int roomId, int customerId, LocalDate checkInDate, LocalDate checkOutDate) {
        this.reservationId = reservationId;
        this.roomId = roomId;
        this.customerId = customerId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = calculateTotal();
    }
    
    // Getters and Setters
    public int getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }
    
    public int getRoomId() {
        return roomId;
    }
    
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    
    public int getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }
    
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    // Methods
    public double calculateTotal() {
        // This method will be overridden by subclasses or calculated based on room price
        // For now, we'll calculate based on number of nights
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        // Default price per night - will be updated when room is assigned
        return nights * 2000.0; // Default price
    }
    
    public void cancelReservation() {
        System.out.println("Reservation " + reservationId + " has been cancelled successfully!");
        System.out.println("Refund amount: $" + totalAmount);
    }
    
    public void displayReservationDetails() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Room ID: " + roomId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("------------------------");
    }
} 