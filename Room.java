public class Room {
    private int roomId;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;
    
    // Constructor
    public Room(int roomId, String roomType, double pricePerNight, boolean isAvailable) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
    }
    
    // Getters and Setters
    public int getRoomId() {
        return roomId;
    }
    
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    
    public double getPricePerNight() {
        return pricePerNight;
    }
    
    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    // Methods
    public void bookRoom() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Room " + roomId + " has been booked successfully!");
        } else {
            System.out.println("Room " + roomId + " is not available for booking.");
        }
    }
    
    public void releaseRoom() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Room " + roomId + " has been released successfully!");
        } else {
            System.out.println("Room " + roomId + " is already available.");
        }
    }
    
    public void displayRoomDetails() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price per Night: $" + pricePerNight);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("------------------------");
    }
} 