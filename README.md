# Electricity Bill Payment System

A desktop-based application for managing electricity bills, developed in Java Swing and MySQL.

## Project Description
This system automates the electricity biling process, including:
- Customer Management
- Bill Calculation (MSEDCL Slab Rates)
- Payment Simulation with QR Code
- Payment History

## Prerequisites
- **Java JDK 8** or higher
- **MySQL Database**
- **MySQL JDBC Driver** (Ensure the jar is in your classpath)

## Database Setup
1. Open MySQL Workbench or Command Line.
2. Run the `database_setup.sql` script provided in the project root.
   - This creates the `electricity_bill_db` database and required tables.
   - **Credentials**: `root` / `@paraspatil7777777` (Hardcoded in `src/com/ebps/util/DBConnection.java`)

## Project Structure
- `src/com/ebps/model`: Data models (Customer, Bill, Payment)
- `src/com/ebps/dao`: Data Access Objects (Database operations)
- `src/com/ebps/ui`: Swing GUI Forms
- `src/com/ebps/util`: Database Connection Utility
- `qr.png`: Place a QR code image in the project root for the payment simulation.

## How to Compile and Run
1. Open a terminal/command prompt in the project folder.
2. Create a `bin` directory if it doesn't exist:
   ```sh
   mkdir bin
   ```
3. Compile the project:
   ```sh
   javac -d bin -sourcepath src src/com/ebps/Main.java
   ```
4. Run the application (ensure JDBC driver is in classpath):
   ```sh
   java -cp "bin;lib\mysql-connector-j-8.4.0.jar" com.ebps.Main
   ```
   *(Note: You need to add the MySQL Connector JAR to the classpath. If you don't have it in a `lib` folder, download it and adjust the path.)*

## Login Credentials
- **Username**: `EBPS`
- **Password**: `EBPSEBPS`

## Features
- **Login**: Secure access for administrators.
- **Dashboard**: Quick access to all features.
- **Add Customer**: Register new customers.
- **Generate Bill**: Calculate bills based on units consumed.
- **View Bills**: Check unpaid bills and make payments.
- **Payment Simulation**: Select bank, enter UPI, and simulate payment with QR code display.
- **Payment History**: View all past transactions.
