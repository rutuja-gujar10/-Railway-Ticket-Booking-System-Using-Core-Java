# 🚆 Railway Ticket Booking System

<div align="center">

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge\&logo=java)
![Console App](https://img.shields.io/badge/Application-Console%20Based-blue?style=for-the-badge)
![OOP](https://img.shields.io/badge/Concepts-OOP-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Project-Completed-success?style=for-the-badge)

### A Simple Java Console Application for Railway Seat Reservation 🎟️

</div>

---

## 📌 Overview

The **Railway Ticket Booking System** is a beginner-friendly Java project that simulates a real-world railway reservation system using **Object-Oriented Programming (OOP)** concepts.

This application allows users to:

* ✅ Check available seats
* ✅ Book railway tickets
* ✅ Cancel booked tickets
* ✅ View booked passenger details
* ✅ Handle booking errors using custom exceptions

The project is designed to strengthen Java fundamentals such as:

* Classes & Objects
* Arrays
* Exception Handling
* Encapsulation
* Constructors
* User Input Handling

---

## ✨ Features

### 🎫 Ticket Booking

Users can reserve seats by entering:

* Passenger Name
* Passenger Age
* Seat Number

### ❌ Ticket Cancellation

Booked tickets can be cancelled anytime.

### 📋 Display Booked Tickets

Shows all booked passenger details with seat numbers.

### 🪑 Seat Availability Check

Displays currently available seats.

### ⚠️ Custom Exception Handling

Uses a custom exception:

```java
SeatNotAvailableException
```

to handle:

* Invalid seat numbers
* Already booked seats
* Cancellation of empty seats

---

## 🏗️ Project Structure

```bash
RailwayTicketBookingSystem/
│
├── src/
│   ├── RailwayTicketBooking/
│   │   ├── Main.java
│   │   ├── Train.java
│   │   ├── Passenger.java
│   │   └── SeatNotAvailableException.java
│   │
│   └── module-info.java
│
├── bin/
└── README.md
```

---

## 🧠 Concepts Used

| Concept            | Usage                                     |
| ------------------ | ----------------------------------------- |
| OOP                | Classes and objects for Train & Passenger |
| Arrays             | Seat storage system                       |
| Exception Handling | Custom booking exceptions                 |
| Constructors       | Object initialization                     |
| Encapsulation      | Data management                           |
| Scanner Class      | User input handling                       |

---

## 🖥️ Sample Menu

```text
--- Railway Ticket Booking System ---
1. Check Available Seats
2. Book Seat
3. Cancel Seat
4. Display Booked Tickets
5. Exit
```

---

## 🚀 How to Run the Project

### 📌 Prerequisites

Make sure you have:

* Java JDK 17 or above
* Any Java IDE (Eclipse / IntelliJ IDEA / VS Code)

---

### ▶️ Run Using Terminal

#### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/RailwayTicketBookingSystem.git
```

#### 2️⃣ Navigate to Project Folder

```bash
cd RailwayTicketBookingSystem
```

#### 3️⃣ Compile the Java Files

```bash
javac src/RailwayTicketBooking/*.java
```

#### 4️⃣ Run the Program

```bash
java RailwayTicketBooking.Main
```

---

## 📸 Example Output

```text
Available Seats:
1 2 3 4 5 6 7 8 9 10

Enter Name: Rahul
Enter Age: 22
Enter Seat Number: 5

Seat booked successfully!
```

---

## 🔥 Future Improvements

Here are some ideas to enhance the project:

* 💾 File handling for data persistence
* 🗄️ Database integration (MySQL)
* 🌐 GUI using Java Swing or JavaFX
* 🔐 Login & Authentication system
* 📱 Online reservation simulation
* 🎟️ PNR generation feature

---

## 👨‍💻 Author

### Developed with ❤️ using Java

If you like this project, consider giving it a ⭐ on GitHub!

---

## 📜 License

This project is open-source and available under the **MIT License**.

---


