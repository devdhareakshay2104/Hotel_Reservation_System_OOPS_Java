#!/bin/bash

echo "Hotel Reservation System"
echo "========================"
echo

echo "Compiling Java files..."
javac *.java

if [ $? -ne 0 ]; then
    echo "Compilation failed! Please check for errors."
    exit 1
fi

echo
echo "Compilation successful!"
echo
echo "Choose which version to run:"
echo "1. Full System (requires MySQL database)"
echo "2. Demo System (works without database)"
echo
read -p "Enter your choice (1 or 2): " choice

case $choice in
    1)
        echo "Starting Full Hotel Reservation System..."
        java HotelReservationSystem
        ;;
    2)
        echo "Starting Demo Hotel Reservation System..."
        java DemoSystem
        ;;
    *)
        echo "Invalid choice! Starting demo system..."
        java DemoSystem
        ;;
esac

echo
echo "System closed." 