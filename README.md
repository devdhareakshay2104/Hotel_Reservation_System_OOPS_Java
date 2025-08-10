# 🏨 Hotel Reservation System

A comprehensive, production-ready hotel reservation system built entirely in Java using Object-Oriented Programming concepts and MySQL database integration. This system demonstrates real-world software development practices with a complete business logic implementation.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [System Architecture](#system-architecture)
- [OOP Concepts Implementation](#oop-concepts-implementation)
- [Database Design](#database-design)
- [Installation & Setup](#installation--setup)
- [Usage Guide](#usage-guide)
- [API Reference](#api-reference)
- [System Flow](#system-flow)
- [Error Handling](#error-handling)
- [Testing](#testing)
- [Performance & Security](#performance--security)
- [Troubleshooting](#troubleshooting)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Project Overview

The Hotel Reservation System is a complete business application that manages the entire lifecycle of hotel room bookings. It's designed to handle customer reservations, room management, payment processing, and administrative operations in a single, integrated platform.

### **What This System Does**
- **Customer Management**: Register and manage customer information
- **Room Management**: Track room availability, types, and pricing
- **Booking System**: Handle reservations with date validation
- **Payment Processing**: Manage payments with multiple methods
- **Reporting**: Generate business insights and analytics
- **Admin Controls**: Comprehensive administrative functions

### **Why This Project Matters**
- Demonstrates enterprise-level Java development
- Shows proper OOP design principles
- Implements real-world business logic
- Includes database integration best practices
- Provides a foundation for commercial applications

## ✨ Features

### 🧑‍💼 Customer Operations
- **Room Search**: Find available rooms by date range
- **Smart Booking**: Book rooms with automatic availability checking
- **Flexible Cancellation**: Cancel bookings with automatic room release
- **Multiple Payment Methods**: Support for CASH, CARD, UPI, NET_BANKING
- **Booking History**: View all past and current reservations
- **Real-time Availability**: Instant room status updates

### 👨‍💼 Admin Operations
- **Room Management**: Add, modify, and remove rooms
- **Customer Database**: Access to all customer information
- **Reservation Overview**: Complete booking management
- **Financial Reports**: Revenue tracking and analytics
- **System Monitoring**: Real-time system status
- **Data Export**: Generate reports for external analysis

### 🔧 Technical Features
- **Database Integration**: Full MySQL database support
- **Data Persistence**: All operations saved to database
- **Transaction Management**: ACID-compliant database operations
- **Input Validation**: Comprehensive data validation
- **Error Handling**: Graceful error management
- **Cross-platform**: Works on Windows, macOS, and Linux

## 🏗️ System Architecture

### **High-Level Architecture**
```
┌─────────────────────────────────────────────────────────────┐
│                    User Interface Layer                     │
├─────────────────────────────────────────────────────────────┤
│                  Business Logic Layer                       │
├─────────────────────────────────────────────────────────────┤
│                   Data Access Layer                        │
├─────────────────────────────────────────────────────────────┤
│                    Database Layer                          │
└─────────────────────────────────────────────────────────────┘
```

### **Component Breakdown**

#### **1. Presentation Layer**
- `HotelReservationSystem.java` - Main user interface
- `DemoSystem.java` - Database-free demonstration version
- Console-based menu system with user input validation

#### **2. Business Logic Layer**
- `Room.java` - Room business logic and state management
- `Customer.java` - Customer information management
- `Reservation.java` - Booking logic and calculations
- `Payment.java` - Payment processing and status management

#### **3. Data Access Layer**
- `DatabaseManager.java` - Database operations abstraction
- SQL query management and result processing
- Connection pooling and resource management

#### **4. Data Layer**
- MySQL database with normalized schema
- Foreign key relationships for data integrity
- Indexed queries for optimal performance

## 🎭 OOP Concepts Implementation

### **1. Classes and Objects**
Each entity in the system is represented by a dedicated class:

- **`Room`**: Represents a physical hotel room
  - Properties: ID, type, price, availability status
  - Behaviors: booking, releasing, status display

- **`Customer`**: Represents a hotel guest
  - Properties: ID, name, email, phone
  - Behaviors: information display, validation

- **`Reservation`**: Represents a room booking
  - Properties: ID, room, customer, dates, amount
  - Behaviors: total calculation, cancellation

- **`Payment`**: Represents a financial transaction
  - Properties: ID, reservation, method, amount, status
  - Behaviors: processing, refunding, status updates

### **2. Encapsulation**
All classes implement proper encapsulation:
- Private attributes with controlled access
- Public methods for external interaction
- Data validation within setter methods
- Business logic encapsulated in appropriate classes

```java
public class Room {
    private int roomId;           // Private attribute
    private boolean isAvailable;  // Private attribute
    
    public void bookRoom() {      // Public method
        if (isAvailable) {
            isAvailable = false;  // Internal state change
            System.out.println("Room booked successfully!");
        }
    }
}
```

### **3. Inheritance (Ready for Extension)**
The system is designed for easy extension:
- Base classes can be extended for specialized room types
- Payment methods can be extended for new payment systems
- Customer types can be extended for loyalty programs

```java
// Future extension example
public class DeluxeRoom extends Room {
    private String amenities;
    private boolean hasBalcony;
    
    // Additional methods for deluxe room features
}
```

### **4. Abstraction**
Complex operations are abstracted into simple interfaces:
- Database operations hidden behind DatabaseManager
- Business logic simplified through method calls
- Complex calculations abstracted into readable methods

### **5. Polymorphism**
The system supports polymorphic behavior:
- Collections can store different entity types
- Methods work with various object types
- Extensible design for future enhancements

## 🗄️ Database Design

### **Database Schema Overview**

#### **Tables Structure**

##### **1. rooms Table**
```sql
CREATE TABLE rooms (
    room_id INT PRIMARY KEY AUTO_INCREMENT,
    room_type VARCHAR(50) NOT NULL,
    price_per_night DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE
);
```
- **Purpose**: Stores all room information
- **Key Features**: Auto-incrementing IDs, price precision, availability tracking
- **Sample Data**: Deluxe ($3000), Standard ($2000), Suite ($5000), Economy ($1500)

##### **2. customers Table**
```sql
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20) NOT NULL
);
```
- **Purpose**: Manages customer information
- **Key Features**: Unique email constraints, phone number storage
- **Data Integrity**: Prevents duplicate customer emails

##### **3. reservations Table**
```sql
CREATE TABLE reservations (
    reservation_id INT PRIMARY KEY AUTO_INCREMENT,
    room_id INT,
    customer_id INT,
    check_in DATE NOT NULL,
    check_out DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (room_id) REFERENCES rooms(room_id),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);
```
- **Purpose**: Tracks all room bookings
- **Key Features**: Foreign key relationships, date validation, amount calculation
- **Relationships**: Links rooms and customers to reservations

##### **4. payments Table**
```sql
CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    reservation_id INT,
    payment_method VARCHAR(50) NOT NULL,
    payment_date DATETIME NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    FOREIGN KEY (reservation_id) REFERENCES reservations(reservation_id)
);
```
- **Purpose**: Manages payment transactions
- **Key Features**: Payment status tracking, method recording, timestamp storage
- **Relationships**: Links payments to specific reservations

### **Database Relationships**
```
rooms (1) ←→ (many) reservations (1) ←→ (1) payments
customers (1) ←→ (many) reservations
```

### **Data Integrity Features**
- **Foreign Key Constraints**: Ensures referential integrity
- **Unique Constraints**: Prevents duplicate customer emails
- **NOT NULL Constraints**: Ensures required data is provided
- **Default Values**: Automatic status and availability settings

## 🚀 Installation & Setup

### **Prerequisites**
- **Java**: Version 8 or higher (JDK recommended)
- **MySQL**: Version 5.7 or higher
- **MySQL JDBC Driver**: mysql-connector-java-8.0.xx.jar
- **Operating System**: Windows, macOS, or Linux

### **Step-by-Step Installation**

#### **1. Database Setup**
```bash
# Start MySQL service
sudo systemctl start mysql  # Linux
# or
net start mysql            # Windows

# Access MySQL as root
mysql -u root -p

# Create database and user
CREATE DATABASE hotel_reservation;
CREATE USER 'hotel_user'@'localhost' IDENTIFIED BY 'your_secure_password';
GRANT ALL PRIVILEGES ON hotel_reservation.* TO 'hotel_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

#### **2. Database Schema Creation**
```bash
# Run the setup script
mysql -u hotel_user -p hotel_reservation < setup_database.sql
```

#### **3. Update Configuration**
Edit `DatabaseManager.java` and update connection details:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/hotel_reservation";
private static final String USER = "hotel_user";
private static final String PASS = "your_secure_password";
```

#### **4. Add JDBC Driver**
Download MySQL JDBC driver and add to classpath:
```bash
# Option 1: Add to current directory
cp mysql-connector-java-8.0.xx.jar ./

# Option 2: Specify in classpath
javac -cp ".:mysql-connector-java-8.0.xx.jar" *.java
```

#### **5. Compile and Run**
```bash
# Compile all Java files
javac *.java

# Run the system
java HotelReservationSystem
```

### **Quick Start (Demo Version)**
For immediate testing without database setup:
```bash
javac *.java
java DemoSystem
```

## 📖 Usage Guide

### **System Startup**
1. **Launch**: Run `java HotelReservationSystem` or `java DemoSystem`
2. **Initialization**: System initializes database and loads sample data
3. **Main Menu**: Choose between Customer and Admin operations

### **Customer Operations Walkthrough**

#### **1. Search Available Rooms**
```
Customer Menu → Search Available Rooms
Enter check-in date: 2025-01-15
Enter check-out date: 2025-01-18
```
**Result**: Displays all available rooms for the specified dates

#### **2. Book a Room**
```
Customer Menu → Book a Room
Enter customer details:
  Name: John Doe
  Email: john@example.com
  Phone: 1234567890
Select room from available options
Enter dates and confirm booking
```
**Result**: Room booked, reservation created, payment required

#### **3. Make Payment**
```
Customer Menu → Make Payment
Enter Reservation ID: 1
Select payment method: CARD
```
**Result**: Payment processed, booking confirmed

#### **4. Cancel Booking**
```
Customer Menu → Cancel Booking
Enter Reservation ID: 1
```
**Result**: Booking cancelled, room released, refund processed

### **Admin Operations Walkthrough**

#### **1. Add New Room**
```
Admin Menu → Add New Room
Enter room type: Premium
Enter price per night: 4000.00
```
**Result**: New room added to system

#### **2. Generate Report**
```
Admin Menu → Generate Report
```
**Result**: Comprehensive system report displayed

#### **3. View All Data**
```
Admin Menu → View All Rooms/Bookings/Customers
```
**Result**: Complete data overview displayed

### **Input Format Guidelines**
- **Dates**: Use yyyy-MM-dd format (e.g., 2025-01-15)
- **Numbers**: Enter valid integers or decimals
- **Text**: Use alphanumeric characters
- **Payment Methods**: CASH, CARD, UPI, NET_BANKING

## 🔌 API Reference

### **Core Classes API**

#### **Room Class**
```java
// Constructor
public Room(int roomId, String roomType, double pricePerNight, boolean isAvailable)

// Methods
public void bookRoom()                    // Books the room
public void releaseRoom()                 // Releases the room
public void displayRoomDetails()          // Shows room information
public boolean isAvailable()              // Checks availability
public void setAvailable(boolean available) // Sets availability
```

#### **Customer Class**
```java
// Constructor
public Customer(int customerId, String name, String email, String phone)

// Methods
public void displayCustomerDetails()      // Shows customer information
public String getName()                   // Gets customer name
public String getEmail()                  // Gets customer email
```

#### **Reservation Class**
```java
// Constructor
public Reservation(int reservationId, int roomId, int customerId, 
                  LocalDate checkInDate, LocalDate checkOutDate)

// Methods
public double calculateTotal()            // Calculates total cost
public void cancelReservation()          // Cancels the reservation
public void displayReservationDetails()  // Shows reservation info
```

#### **Payment Class**
```java
// Constructor
public Payment(int paymentId, int reservationId, String paymentMethod, double amount)

// Methods
public void processPayment()              // Processes the payment
public void refundPayment()               // Refunds the payment
public void displayPaymentDetails()       // Shows payment information
```

#### **DatabaseManager Class**
```java
// Static Methods
public static void initializeDatabase()   // Sets up database
public static List<Room> getAvailableRooms() // Gets available rooms
public static void addReservation(Reservation res) // Adds reservation
public static void generateReport()       // Generates system report
```

### **Database Operations API**

#### **Room Operations**
```java
getAllRooms()           // Retrieve all rooms
getAvailableRooms()     // Get available rooms only
updateRoomAvailability() // Update room status
```

#### **Customer Operations**
```java
addCustomer()           // Add new customer
getCustomerById()       // Retrieve customer by ID
```

#### **Reservation Operations**
```java
addReservation()        // Create new reservation
cancelReservation()     // Cancel existing reservation
getAllReservations()    // Get all reservations
```

#### **Payment Operations**
```java
addPayment()            // Add payment record
updatePaymentStatus()   // Update payment status
```

## 🔄 System Flow

### **Complete Booking Process Flow**

```
1. Customer Search
   ↓
2. Room Selection
   ↓
3. Customer Registration
   ↓
4. Reservation Creation
   ↓
5. Payment Processing
   ↓
6. Confirmation
   ↓
7. Database Update
```

### **Detailed Flow Steps**

#### **Step 1: Room Search**
- Customer enters check-in and check-out dates
- System validates date logic (check-in < check-out)
- Database query finds available rooms
- Results displayed to customer

#### **Step 2: Room Selection**
- Customer views available room options
- System shows room details (type, price, amenities)
- Customer selects preferred room
- System validates room availability

#### **Step 3: Customer Registration**
- New customers provide personal information
- System validates email format and phone numbers
- Customer record created in database
- Unique customer ID generated

#### **Step 4: Reservation Creation**
- System calculates total cost based on nights
- Reservation record created with all details
- Room availability updated to false
- Reservation ID generated and displayed

#### **Step 5: Payment Processing**
- Customer selects payment method
- Payment object created with reservation details
- Payment processing simulated (90% success rate)
- Payment status updated based on result

#### **Step 6: Confirmation**
- Success message displayed to customer
- Reservation details shown
- Payment confirmation provided
- Room officially booked

#### **Step 7: Database Update**
- All records saved to database
- Room availability permanently updated
- Customer and reservation linked
- Payment transaction recorded

### **Cancellation Flow**
```
1. Customer Requests Cancellation
   ↓
2. System Validates Reservation
   ↓
3. Room Released (Availability = true)
   ↓
4. Reservation Deleted
   ↓
5. Payment Refunded
   ↓
6. Confirmation Sent
```

## ⚠️ Error Handling

### **Input Validation**
- **Date Validation**: Ensures logical date sequences
- **Number Validation**: Prevents invalid numeric inputs
- **Text Validation**: Sanitizes string inputs
- **Format Validation**: Enforces proper input formats

### **Business Logic Validation**
- **Room Availability**: Checks before booking
- **Customer Existence**: Validates customer IDs
- **Reservation Status**: Ensures valid operations
- **Payment Validation**: Verifies payment methods

### **Database Error Handling**
- **Connection Errors**: Graceful connection failure handling
- **Query Errors**: SQL exception management
- **Transaction Rollback**: Automatic rollback on failures
- **Resource Cleanup**: Proper connection and statement cleanup

### **User Experience Error Handling**
- **Clear Error Messages**: User-friendly error descriptions
- **Recovery Options**: Suggestions for fixing errors
- **Graceful Degradation**: System continues operation when possible
- **Input Retry**: Allows users to correct input errors

## 🧪 Testing

### **Testing Strategy**
The system includes comprehensive testing at multiple levels:

#### **1. Unit Testing**
- Individual class method testing
- Input validation testing
- Business logic verification
- Edge case handling

#### **2. Integration Testing**
- Database operation testing
- Class interaction testing
- End-to-end workflow testing
- Error condition testing

#### **3. User Acceptance Testing**
- Menu navigation testing
- Input/output validation
- Business process verification
- User experience testing

### **Test Scenarios**

#### **Room Management Tests**
- Room creation and modification
- Availability status updates
- Price validation and updates
- Room type management

#### **Customer Management Tests**
- Customer registration and updates
- Email uniqueness validation
- Phone number formatting
- Customer data retrieval

#### **Reservation Tests**
- Date validation logic
- Cost calculation accuracy
- Room availability checking
- Cancellation processing

#### **Payment Tests**
- Payment method validation
- Amount calculation accuracy
- Status update processing
- Refund handling

### **Testing Tools and Methods**
- **Manual Testing**: Console-based user interaction testing
- **Code Review**: Static code analysis and review
- **Integration Testing**: Database and system integration verification
- **Performance Testing**: Response time and resource usage testing

## 🚀 Performance & Security

### **Performance Optimizations**
- **Efficient Queries**: Optimized SQL statements with proper indexing
- **Connection Management**: Efficient database connection handling
- **Memory Management**: Minimal object creation and proper cleanup
- **Algorithm Efficiency**: Optimized business logic algorithms

### **Security Features**
- **SQL Injection Prevention**: Prepared statements for all database queries
- **Input Sanitization**: Comprehensive input validation and cleaning
- **Access Control**: Admin vs. customer operation separation
- **Data Encryption**: Secure database connection handling

### **Scalability Considerations**
- **Modular Design**: Easy to extend and modify
- **Database Optimization**: Proper indexing and query optimization
- **Resource Management**: Efficient memory and connection usage
- **Extensible Architecture**: Ready for additional features

## 🔧 Troubleshooting

### **Common Issues and Solutions**

#### **1. Compilation Errors**
```bash
# Error: Cannot find symbol
# Solution: Ensure all Java files are in the same directory
javac *.java

# Error: Package not found
# Solution: Check import statements and classpath
```

#### **2. Database Connection Issues**
```bash
# Error: Connection refused
# Solution: Check MySQL service status
sudo systemctl status mysql

# Error: Access denied
# Solution: Verify database credentials and user privileges
mysql -u hotel_user -p
```

#### **3. Runtime Errors**
```bash
# Error: ClassNotFoundException
# Solution: Ensure all compiled classes are present
ls *.class

# Error: InputMismatchException
# Solution: Use correct input format (dates: yyyy-MM-dd)
```

#### **4. Performance Issues**
```bash
# Slow database queries
# Solution: Check database indexes and query optimization
EXPLAIN SELECT * FROM rooms WHERE is_available = true;

# Memory issues
# Solution: Monitor JVM memory usage and optimize object creation
```

### **Debug Mode**
Enable debug logging by modifying the system:
```java
// Add debug statements to DatabaseManager
System.out.println("DEBUG: Executing query: " + sql);
System.out.println("DEBUG: Query result: " + resultSet.getRow());
```

### **Database Diagnostics**
```sql
-- Check table status
SHOW TABLE STATUS;

-- Verify data integrity
SELECT COUNT(*) FROM rooms;
SELECT COUNT(*) FROM customers;
SELECT COUNT(*) FROM reservations;
SELECT COUNT(*) FROM payments;

-- Check foreign key constraints
SELECT * FROM information_schema.KEY_COLUMN_USAGE 
WHERE TABLE_SCHEMA = 'hotel_reservation';
```

## 🔮 Future Enhancements

### **Short-term Improvements**
- **Web Interface**: HTML/CSS/JavaScript frontend
- **Mobile App**: Android/iOS mobile application
- **Email Notifications**: Automated booking confirmations
- **Advanced Reporting**: Detailed analytics and insights

### **Medium-term Features**
- **Multi-hotel Support**: Chain hotel management
- **Customer Loyalty**: Points and rewards system
- **Room Categories**: Enhanced room type management
- **Payment Gateway**: Real payment processing integration

### **Long-term Vision**
- **AI Integration**: Smart pricing and demand prediction
- **IoT Integration**: Smart room management
- **Cloud Deployment**: Scalable cloud infrastructure
- **API Development**: RESTful API for third-party integration

### **Technical Enhancements**
- **Spring Framework**: Modern Java framework integration
- **Hibernate ORM**: Object-relational mapping
- **Microservices**: Service-oriented architecture
- **Containerization**: Docker and Kubernetes deployment

## 🤝 Contributing

### **How to Contribute**
1. **Fork the Repository**: Create your own copy
2. **Create Feature Branch**: Work on new features
3. **Make Changes**: Implement improvements
4. **Test Thoroughly**: Ensure all tests pass
5. **Submit Pull Request**: Share your contributions

### **Development Guidelines**
- **Code Style**: Follow Java coding conventions
- **Documentation**: Update documentation for changes
- **Testing**: Include tests for new features
- **Review Process**: Code review before merging

### **Areas for Contribution**
- **Bug Fixes**: Identify and fix system issues
- **Feature Development**: Add new functionality
- **Documentation**: Improve project documentation
- **Testing**: Enhance test coverage
- **Performance**: Optimize system performance

## 📄 License

This project is open source and available under the **MIT License**.

### **MIT License Terms**
- **Permission**: Use, modify, and distribute freely
- **Attribution**: Include original license and copyright notice
- **Liability**: No warranty or liability for damages
- **Commercial Use**: Allowed for commercial purposes

### **Copyright Notice**
```
Copyright (c) 2025 Hotel Reservation System
Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## 📞 Support & Contact

### **Getting Help**
- **Documentation**: Check this README and project files
- **Issues**: Report bugs and request features
- **Discussions**: Join community discussions
- **Email**: Contact project maintainers

### **Community Resources**
- **GitHub Issues**: Bug reports and feature requests
- **Wiki**: Additional documentation and guides
- **Examples**: Sample usage and code examples
- **Tutorials**: Step-by-step learning guides

---

## 🎉 **Quick Start Summary**

1. **Clone/Download** the project files
2. **Set up MySQL** database using `setup_database.sql`
3. **Update credentials** in `DatabaseManager.java`
4. **Compile**: `javac *.java`
5. **Run**: `java HotelReservationSystem`
6. **Demo version**: `java DemoSystem` (no database required)

**Enjoy your Hotel Reservation System! 🏨✨** 