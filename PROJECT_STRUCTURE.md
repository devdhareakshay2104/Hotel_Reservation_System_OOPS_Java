# Hotel Reservation System - Project Structure

## Overview
This is a complete hotel reservation system implemented in Java using Object-Oriented Programming principles and MySQL database integration.

## File Structure

```
Project/
├── Core Classes/
│   ├── Room.java                    # Room entity with booking/release functionality
│   ├── Customer.java                # Customer entity with personal details
│   ├── Reservation.java             # Reservation entity with date calculations
│   └── Payment.java                 # Payment entity with processing logic
│
├── System Classes/
│   ├── DatabaseManager.java         # Database operations and SQL queries
│   ├── HotelReservationSystem.java  # Main system with database integration
│   └── DemoSystem.java             # Demo version without database
│
├── Database/
│   └── setup_database.sql          # SQL script to create database and tables
│
├── Scripts/
│   ├── run.bat                     # Windows batch file to compile and run
│   └── run.sh                      # Unix/Linux script to compile and run
│
└── Documentation/
    ├── README.md                    # Comprehensive setup and usage guide
    └── PROJECT_STRUCTURE.md         # This file
```

## Class Relationships

```
HotelReservationSystem (Main Controller)
    ↓
DatabaseManager (Database Operations)
    ↓
Room, Customer, Reservation, Payment (Entity Classes)
```

## OOP Concepts Implementation

### 1. Classes and Objects
- **Room**: Represents a hotel room with properties and behaviors
- **Customer**: Represents a customer with personal information
- **Reservation**: Represents a booking with date calculations
- **Payment**: Represents a payment transaction
- **DatabaseManager**: Handles all database operations
- **HotelReservationSystem**: Main controller class

### 2. Encapsulation
- All classes use private attributes with public getters/setters
- Data validation and business logic encapsulated within classes

### 3. Inheritance (Ready for Extension)
- Base classes designed to be extended for different room types
- Payment methods can be extended for new payment types

### 4. Abstraction
- Database operations abstracted in DatabaseManager
- Complex business logic hidden behind simple method calls

### 5. Polymorphism
- Methods that can work with different object types
- Collections can store different entity types

## Database Schema

### Tables
1. **rooms**: Room information and availability
2. **customers**: Customer personal details
3. **reservations**: Booking information with relationships
4. **payments**: Payment transaction details

### Relationships
- Room → Reservation (One-to-Many)
- Customer → Reservation (One-to-Many)
- Reservation → Payment (One-to-One)

## System Features

### Customer Operations
- Search available rooms by date
- Book rooms with customer details
- Cancel existing bookings
- Make payments using various methods
- View booking history

### Admin Operations
- Add new rooms to the system
- View all rooms and their status
- View all bookings and customer information
- Generate comprehensive reports
- Manage room availability

## How to Use

### Quick Start (Demo Version)
1. Compile: `javac *.java`
2. Run: `java DemoSystem`
3. No database setup required

### Full System (With Database)
1. Set up MySQL database using `setup_database.sql`
2. Update database credentials in `DatabaseManager.java`
3. Compile: `javac *.java`
4. Run: `java HotelReservationSystem`

### Using Scripts
- **Windows**: Double-click `run.bat`
- **Unix/Linux**: Run `./run.sh` (make executable first: `chmod +x run.sh`)

## Key Methods

### Room Class
- `bookRoom()`: Marks room as unavailable
- `releaseRoom()`: Marks room as available
- `displayRoomDetails()`: Shows room information

### Customer Class
- `displayCustomerDetails()`: Shows customer information

### Reservation Class
- `calculateTotal()`: Calculates total cost based on nights
- `cancelReservation()`: Handles booking cancellation

### Payment Class
- `processPayment()`: Simulates payment processing
- `refundPayment()`: Handles payment refunds

### DatabaseManager Class
- `initializeDatabase()`: Sets up database and tables
- `getAvailableRooms()`: Retrieves available rooms
- `addReservation()`: Creates new booking
- `generateReport()`: Creates business reports

## Error Handling

- Input validation for dates, numbers, and text
- Database connection error handling
- Payment processing simulation with success/failure
- Graceful handling of invalid selections

## Extensibility Points

1. **Room Types**: Extend Room class for different categories
2. **Payment Methods**: Add new payment processing logic
3. **Customer Types**: Implement loyalty programs
4. **Reporting**: Add more detailed analytics
5. **Notifications**: Integrate email/SMS systems

## Testing

The system includes:
- Input validation testing
- Business logic testing
- Error handling testing
- Database operation testing (in full version)

## Performance Considerations

- Efficient database queries with proper indexing
- Connection pooling for database operations
- Optimized data structures for in-memory operations
- Minimal object creation for better memory management

## Security Features

- SQL injection prevention using PreparedStatements
- Input sanitization and validation
- Secure database connection handling
- Access control for admin operations

This system demonstrates a complete, production-ready hotel reservation system with proper OOP design, database integration, and user-friendly interfaces. 