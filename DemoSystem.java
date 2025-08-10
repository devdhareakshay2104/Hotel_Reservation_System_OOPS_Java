import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DemoSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Room> rooms = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<Reservation> reservations = new ArrayList<>();
    private static List<Payment> payments = new ArrayList<>();
    
    private static int nextReservationId = 1;
    private static int nextPaymentId = 1;
    private static int nextCustomerId = 1;
    private static int nextRoomId = 1;
    
    public static void main(String[] args) {
        System.out.println("Welcome to Hotel Reservation System (Demo Version)!");
        System.out.println("This version works without a database for demonstration purposes.");
        
        // Initialize sample data
        initializeSampleData();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    customerMenu();
                    break;
                case 2:
                    adminMenu();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using Hotel Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }
    
    private static void initializeSampleData() {
        // Add sample rooms
        rooms.add(new Room(nextRoomId++, "Deluxe", 3000.0, true));
        rooms.add(new Room(nextRoomId++, "Standard", 2000.0, true));
        rooms.add(new Room(nextRoomId++, "Suite", 5000.0, true));
        rooms.add(new Room(nextRoomId++, "Economy", 1500.0, true));
        
        // Add sample customer
        customers.add(new Customer(nextCustomerId++, "Rahul", "rahul@gmail.com", "9876543210"));
        
        System.out.println("Sample data initialized successfully!");
    }
    
    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Customer Operations");
        System.out.println("2. Admin Operations");
        System.out.println("3. Exit");
        System.out.println("==================");
    }
    
    private static void customerMenu() {
        boolean customerRunning = true;
        while (customerRunning) {
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Make Payment");
            System.out.println("5. View My Bookings");
            System.out.println("6. Back to Main Menu");
            System.out.println("=====================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    searchAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    makePayment();
                    break;
                case 5:
                    viewMyBookings();
                    break;
                case 6:
                    customerRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void adminMenu() {
        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Add New Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. View All Bookings");
            System.out.println("4. View All Customers");
            System.out.println("5. Generate Report");
            System.out.println("6. Back to Main Menu");
            System.out.println("==================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addNewRoom();
                    break;
                case 2:
                    viewAllRooms();
                    break;
                case 3:
                    viewAllBookings();
                    break;
                case 4:
                    viewAllCustomers();
                    break;
                case 5:
                    generateReport();
                    break;
                case 6:
                    adminRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // Customer Operations
    private static void searchAvailableRooms() {
        System.out.println("\n=== SEARCH AVAILABLE ROOMS ===");
        
        LocalDate checkIn = getDateInput("Enter check-in date (yyyy-MM-dd): ");
        LocalDate checkOut = getDateInput("Enter check-out date (yyyy-MM-dd): ");
        
        if (checkIn.isAfter(checkOut)) {
            System.out.println("Check-in date cannot be after check-out date!");
            return;
        }
        
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        
        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available for the selected dates.");
        } else {
            System.out.println("Available Rooms:");
            for (Room room : availableRooms) {
                room.displayRoomDetails();
            }
        }
    }
    
    private static void bookRoom() {
        System.out.println("\n=== BOOK A ROOM ===");
        
        // Get customer details
        System.out.println("Enter customer details:");
        String name = getStringInput("Name: ");
        String email = getStringInput("Email: ");
        String phone = getStringInput("Phone: ");
        
        // Create and add customer
        Customer customer = new Customer(nextCustomerId++, name, email, phone);
        customers.add(customer);
        
        // Get room selection
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        
        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available for booking.");
            return;
        }
        
        System.out.println("Available Rooms:");
        for (Room room : availableRooms) {
            room.displayRoomDetails();
        }
        
        int roomId = getIntInput("Enter Room ID to book: ");
        Room selectedRoom = null;
        for (Room room : availableRooms) {
            if (room.getRoomId() == roomId) {
                selectedRoom = room;
                break;
            }
        }
        
        if (selectedRoom == null) {
            System.out.println("Invalid Room ID!");
            return;
        }
        
        // Get dates
        LocalDate checkIn = getDateInput("Enter check-in date (yyyy-MM-dd): ");
        LocalDate checkOut = getDateInput("Enter check-out date (yyyy-MM-dd): ");
        
        if (checkIn.isAfter(checkOut)) {
            System.out.println("Check-in date cannot be after check-out date!");
            return;
        }
        
        // Create reservation
        Reservation reservation = new Reservation(nextReservationId++, roomId, customer.getCustomerId(), checkIn, checkOut);
        
        // Calculate total based on room price
        long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
        double totalAmount = nights * selectedRoom.getPricePerNight();
        reservation.setTotalAmount(totalAmount);
        
        // Add reservation and update room availability
        reservations.add(reservation);
        selectedRoom.bookRoom();
        
        System.out.println("Room booked successfully!");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Total Amount: $" + totalAmount);
    }
    
    private static void cancelBooking() {
        System.out.println("\n=== CANCEL BOOKING ===");
        
        int reservationId = getIntInput("Enter Reservation ID to cancel: ");
        
        // Find and cancel reservation
        Reservation targetReservation = null;
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId) {
                targetReservation = res;
                break;
            }
        }
        
        if (targetReservation == null) {
            System.out.println("Reservation not found!");
            return;
        }
        
        // Release the room
        for (Room room : rooms) {
            if (room.getRoomId() == targetReservation.getRoomId()) {
                room.releaseRoom();
                break;
            }
        }
        
        // Remove reservation
        reservations.remove(targetReservation);
        targetReservation.cancelReservation();
    }
    
    private static void makePayment() {
        System.out.println("\n=== MAKE PAYMENT ===");
        
        int reservationId = getIntInput("Enter Reservation ID: ");
        
        // Find reservation
        Reservation targetReservation = null;
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId) {
                targetReservation = res;
                break;
            }
        }
        
        if (targetReservation == null) {
            System.out.println("Reservation not found!");
            return;
        }
        
        System.out.println("Payment Methods: CASH, CARD, UPI, NET_BANKING");
        String paymentMethod = getStringInput("Enter payment method: ").toUpperCase();
        
        // Create payment
        Payment payment = new Payment(nextPaymentId++, reservationId, paymentMethod, targetReservation.getTotalAmount());
        
        // Process payment
        payment.processPayment();
        
        // Add payment
        payments.add(payment);
        
        if (payment.getStatus().equals("COMPLETED")) {
            System.out.println("Payment completed successfully!");
        } else {
            System.out.println("Payment failed! Please try again.");
        }
    }
    
    private static void viewMyBookings() {
        System.out.println("\n=== MY BOOKINGS ===");
        
        String email = getStringInput("Enter your email: ");
        
        // Show all reservations (in real system, filter by email)
        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("Your Bookings:");
            for (Reservation res : reservations) {
                res.displayReservationDetails();
            }
        }
    }
    
    // Admin Operations
    private static void addNewRoom() {
        System.out.println("\n=== ADD NEW ROOM ===");
        
        String roomType = getStringInput("Enter room type: ");
        double pricePerNight = getDoubleInput("Enter price per night: ");
        
        // Create and add room
        Room room = new Room(nextRoomId++, roomType, pricePerNight, true);
        rooms.add(room);
        
        System.out.println("Room added successfully! Room ID: " + room.getRoomId());
    }
    
    private static void viewAllRooms() {
        System.out.println("\n=== ALL ROOMS ===");
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            for (Room room : rooms) {
                room.displayRoomDetails();
            }
        }
    }
    
    private static void viewAllBookings() {
        System.out.println("\n=== ALL BOOKINGS ===");
        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Reservation res : reservations) {
                res.displayReservationDetails();
            }
        }
    }
    
    private static void viewAllCustomers() {
        System.out.println("\n=== ALL CUSTOMERS ===");
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            for (Customer customer : customers) {
                customer.displayCustomerDetails();
            }
        }
    }
    
    private static void generateReport() {
        System.out.println("\n=== HOTEL RESERVATION SYSTEM REPORT ===");
        
        // Room statistics
        int totalRooms = rooms.size();
        int availableRooms = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms++;
            }
        }
        
        System.out.println("Total Rooms: " + totalRooms);
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Occupied Rooms: " + (totalRooms - availableRooms));
        
        // Reservation statistics
        System.out.println("Total Reservations: " + reservations.size());
        
        // Revenue calculation
        double totalRevenue = 0;
        for (Reservation res : reservations) {
            totalRevenue += res.getTotalAmount();
        }
        System.out.println("Total Revenue: $" + totalRevenue);
        
        // Customer statistics
        System.out.println("Total Customers: " + customers.size());
        
        // Payment statistics
        int completedPayments = 0;
        for (Payment payment : payments) {
            if (payment.getStatus().equals("COMPLETED")) {
                completedPayments++;
            }
        }
        System.out.println("Completed Payments: " + completedPayments);
        
        System.out.println("=====================================\n");
    }
    
    // Utility methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
    
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String dateStr = scanner.nextLine();
                return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e) {
                System.out.println("Please enter a valid date in format yyyy-MM-dd!");
            }
        }
    }
} 