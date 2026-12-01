 🏨 Hotel Management System (Java Swing + MySQL)

A desktop-based CRUD application built with Java Swing and JDBC to manage hotel room bookings, guest records, room reassignments, and check-outs.

## ✨ Features
- **Book Room (Create):** Register new guests with room numbers and contact details.
- **View Bookings (Read):** Live JTable view synced with MySQL on startup and after every operation.
- **Change Room (Update):** Reassign a guest's room number using their Booking ID.
- **Check Out (Delete):** Remove guest records upon check-out.

## 🛠️ Tech Stack
- **Language:** Java (JDK 25)
- **GUI Framework:** Java Swing (`JFrame`, `JTable`, `BorderLayout`, `GridLayout`)
- **Database:** MySQL (`simple_hotel`)
- **Connectivity:** JDBC (`mysql-connector-j`)

## ⚙️ Setup & Run Instructions
1. **Database Setup:**
   Create a MySQL database named `simple_hotel` with a `bookings` table (`booking_id`, `guest_name`, `room_number`, `phone`).
2. **Configure Credentials:**
   Open `HotelSystem.java` and update `USER` and `PASSWORD` with your local MySQL credentials.
3. **Compile & Run:**
   Make sure `mysql-connector-j` is added to your classpath, then compile and run `HotelSystem.java`.
