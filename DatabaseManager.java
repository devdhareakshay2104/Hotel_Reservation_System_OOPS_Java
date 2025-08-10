import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hotel_reservation";
    private static final String USER = "root";
    private static final String PASS = "password";
    
    // Initialize database and create tables
    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            createTables(conn);
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.out.println("Database initialization failed: " + e.getMessage());
        }
    }
    
    private static void createTables(Connection conn) throws SQLException {
        // Create rooms table
        String createRoomsTable = """
            CREATE TABLE IF NOT EXISTS rooms (
                room_id INT PRIMARY KEY AUTO_INCREMENT,
                room_type VARCHAR(50) NOT NULL,
                price_per_night DECIMAL(10,2) NOT NULL,
                is_available BOOLEAN DEFAULT TRUE
            )
        """;
        
        // Create customers table
        String createCustomersTable = """
            CREATE TABLE IF NOT EXISTS customers (
                customer_id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                email VARCHAR(100) UNIQUE NOT NULL,
                phone VARCHAR(20) NOT NULL
            )
        """;
        
        // Create reservations table
        String createReservationsTable = """
            CREATE TABLE IF NOT EXISTS reservations (
                reservation_id INT PRIMARY KEY AUTO_INCREMENT,
                room_id INT,
                customer_id INT,
                check_in DATE NOT NULL,
                check_out DATE NOT NULL,
                total_amount DECIMAL(10,2) NOT NULL,
                FOREIGN KEY (room_id) REFERENCES rooms(room_id),
                FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
            )
        """;
        
        // Create payments table
        String createPaymentsTable = """
            CREATE TABLE IF NOT EXISTS payments (
                payment_id INT PRIMARY KEY AUTO_INCREMENT,
                reservation_id INT,
                payment_method VARCHAR(50) NOT NULL,
                payment_date DATETIME NOT NULL,
                amount DECIMAL(10,2) NOT NULL,
                status VARCHAR(20) DEFAULT 'PENDING',
                FOREIGN KEY (reservation_id) REFERENCES reservations(reservation_id)
            )
        """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createRoomsTable);
            stmt.execute(createCustomersTable);
            stmt.execute(createReservationsTable);
            stmt.execute(createPaymentsTable);
        }
        
        // Insert sample data
        insertSampleData(conn);
    }
    
    private static void insertSampleData(Connection conn) throws SQLException {
        // Insert sample rooms
        String insertRooms = "INSERT IGNORE INTO rooms (room_id, room_type, price_per_night, is_available) VALUES " +
                           "(1, 'Deluxe', 3000.00, true), " +
                           "(2, 'Standard', 2000.00, true), " +
                           "(3, 'Suite', 5000.00, true), " +
                           "(4, 'Economy', 1500.00, true)";
        
        // Insert sample customer
        String insertCustomer = "INSERT IGNORE INTO customers (customer_id, name, email, phone) VALUES " +
                              "(1, 'Rahul', 'rahul@gmail.com', '9876543210')";
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(insertRooms);
            stmt.execute(insertCustomer);
        }
    }
    
    // Room operations
    public static List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Room room = new Room(
                    rs.getInt("room_id"),
                    rs.getString("room_type"),
                    rs.getDouble("price_per_night"),
                    rs.getBoolean("is_available")
                );
                rooms.add(room);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching rooms: " + e.getMessage());
        }
        return rooms;
    }
    
    public static List<Room> getAvailableRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE is_available = true";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Room room = new Room(
                    rs.getInt("room_id"),
                    rs.getString("room_type"),
                    rs.getDouble("price_per_night"),
                    rs.getBoolean("is_available")
                );
                rooms.add(room);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching available rooms: " + e.getMessage());
        }
        return rooms;
    }
    
    public static void updateRoomAvailability(int roomId, boolean isAvailable) {
        String sql = "UPDATE rooms SET is_available = ? WHERE room_id = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBoolean(1, isAvailable);
            pstmt.setInt(2, roomId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Error updating room availability: " + e.getMessage());
        }
    }
    
    // Customer operations
    public static void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.executeUpdate();
            
            System.out.println("Customer added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding customer: " + e.getMessage());
        }
    }
    
    public static Customer getCustomerById(int customerId) {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching customer: " + e.getMessage());
        }
        return null;
    }
    
    // Reservation operations
    public static void addReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations (room_id, customer_id, check_in, check_out, total_amount) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, reservation.getRoomId());
            pstmt.setInt(2, reservation.getCustomerId());
            pstmt.setDate(3, Date.valueOf(reservation.getCheckInDate()));
            pstmt.setDate(4, Date.valueOf(reservation.getCheckOutDate()));
            pstmt.setDouble(5, reservation.getTotalAmount());
            pstmt.executeUpdate();
            
            // Update room availability
            updateRoomAvailability(reservation.getRoomId(), false);
            
            System.out.println("Reservation added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding reservation: " + e.getMessage());
        }
    }
    
    public static void cancelReservation(int reservationId) {
        // First get the room_id from the reservation
        String getRoomSql = "SELECT room_id FROM reservations WHERE reservation_id = ?";
        String deleteReservationSql = "DELETE FROM reservations WHERE reservation_id = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            // Get room_id
            int roomId = 0;
            try (PreparedStatement pstmt = conn.prepareStatement(getRoomSql)) {
                pstmt.setInt(1, reservationId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    roomId = rs.getInt("room_id");
                }
            }
            
            // Delete reservation
            try (PreparedStatement pstmt = conn.prepareStatement(deleteReservationSql)) {
                pstmt.setInt(1, reservationId);
                pstmt.executeUpdate();
            }
            
            // Update room availability
            if (roomId > 0) {
                updateRoomAvailability(roomId, true);
            }
            
            System.out.println("Reservation cancelled successfully!");
        } catch (SQLException e) {
            System.out.println("Error cancelling reservation: " + e.getMessage());
        }
    }
    
    public static List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservations";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Reservation reservation = new Reservation(
                    rs.getInt("reservation_id"),
                    rs.getInt("room_id"),
                    rs.getInt("customer_id"),
                    rs.getDate("check_in").toLocalDate(),
                    rs.getDate("check_out").toLocalDate()
                );
                reservation.setTotalAmount(rs.getDouble("total_amount"));
                reservations.add(reservation);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching reservations: " + e.getMessage());
        }
        return reservations;
    }
    
    // Payment operations
    public static void addPayment(Payment payment) {
        String sql = "INSERT INTO payments (reservation_id, payment_method, payment_date, amount, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, payment.getReservationId());
            pstmt.setString(2, payment.getPaymentMethod());
            pstmt.setTimestamp(3, Timestamp.valueOf(payment.getPaymentDate()));
            pstmt.setDouble(4, payment.getAmount());
            pstmt.setString(5, payment.getStatus());
            pstmt.executeUpdate();
            
            System.out.println("Payment added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding payment: " + e.getMessage());
        }
    }
    
    public static void updatePaymentStatus(int paymentId, String status) {
        String sql = "UPDATE payments SET status = ? WHERE payment_id = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, paymentId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Error updating payment status: " + e.getMessage());
        }
    }
    
    // Report generation
    public static void generateReport() {
        System.out.println("\n=== HOTEL RESERVATION SYSTEM REPORT ===");
        
        // Room statistics
        List<Room> allRooms = getAllRooms();
        List<Room> availableRooms = getAvailableRooms();
        
        System.out.println("Total Rooms: " + allRooms.size());
        System.out.println("Available Rooms: " + availableRooms.size());
        System.out.println("Occupied Rooms: " + (allRooms.size() - availableRooms.size()));
        
        // Reservation statistics
        List<Reservation> reservations = getAllReservations();
        System.out.println("Total Reservations: " + reservations.size());
        
        // Revenue calculation
        double totalRevenue = 0;
        for (Reservation res : reservations) {
            totalRevenue += res.getTotalAmount();
        }
        System.out.println("Total Revenue: $" + totalRevenue);
        
        System.out.println("=====================================\n");
    }
} 