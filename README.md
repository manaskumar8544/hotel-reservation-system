# 🏨 Hotel Reservation Application

![Java](https://img.shields.io/badge/Java-17-orange)
![OOP](https://img.shields.io/badge/OOP-Concepts-blue)
![CLI](https://img.shields.io/badge/Application-CLI-green)
![Status](https://img.shields.io/badge/Project-Completed-brightgreen)

A **Java-based Command Line Hotel Reservation System** that allows customers to create accounts, search available rooms, and make reservations.

This project was developed as part of the **Accenture Developer Training Program**.

The application demonstrates **Object-Oriented Programming (OOP)**, **Layered Architecture**, and the **Java Collections Framework**.

---

# 🚀 Features

## 👤 Customer Features

* Create a new account
* Search for available rooms
* Book a room
* View personal reservations

---

## 👨‍💼 Admin Features

* View all customers
* View all rooms
* View all reservations
* Add rooms to the system

---

# 🏗️ System Architecture

This project follows a **Layered Architecture**, commonly used in enterprise applications.

```
User (CLI)
     │
     ▼
UI Layer
(MainMenu, AdminMenu)
     │
     ▼
API Layer
(HotelResource, AdminResource)
     │
     ▼
Service Layer
(CustomerService, ReservationService)
     │
     ▼
Model Layer
(Customer, Room, Reservation)
```

---

# 📂 Project Structure

```
hotel-reservation-system
│
├── src
│   ├── api
│   │   ├── AdminResource.java
│   │   └── HotelResource.java
│   │
│   ├── model
│   │   ├── Customer.java
│   │   ├── IRoom.java
│   │   ├── Room.java
│   │   ├── FreeRoom.java
│   │   ├── Reservation.java
│   │   └── RoomType.java
│   │
│   ├── service
│   │   ├── CustomerService.java
│   │   └── ReservationService.java
│   │
│   └── ui
│       ├── Main.java
│       ├── MainMenu.java
│       └── AdminMenu.java
│
└── README.md
```

---

# ⚙️ Technologies Used

* Java
* IntelliJ IDEA
* Java Collections Framework
* Object-Oriented Programming
* Command Line Interface (CLI)

---

# ▶️ How to Run the Application

1. Open the project in **IntelliJ IDEA**

2. Navigate to:

```
src/ui/Main.java
```

3. Run the `main()` method.

---

# 🖥️ Application Menu

```
Main Menu

1. Find and reserve a room
2. See my reservations
3. Create an account
4. Admin
5. Exit
```

---

# 📋 Example Flow

### Step 1 — Create Account

```
3
Enter Email: user@gmail.com
Enter First Name: John
Enter Last Name: Doe
```

Output:

```
Account created successfully
```

---

### Step 2 — Add Room (Admin)

```
4 → Admin Menu
4 → Add Room
```

Example:

```
Room Number: 101
Price: 200
Room Type: SINGLE
```

---

### Step 3 — Book Room

```
1 → Find and reserve a room
```

Example:

```
Enter check-in date: 2026-12-23
Enter check-out date: 2026-12-25
```

Available rooms will be displayed and can be reserved.

---

# 🧠 Key Concepts Demonstrated

* Object-Oriented Programming
* Encapsulation
* Interfaces
* Inheritance
* Polymorphism
* Singleton Pattern
* Collections Framework
* Exception Handling
* Layered Architecture

---

# 🎯 Project Type

**Accenture Developer Training Project**

This project was created during the **Accenture Developer Training Program** to demonstrate Java programming, software design principles, and application architecture.

---

# 👨‍💻 Author

**Manas**

GitHub
https://github.com/manaskumar8544

---

# 📜 License

This project is for **educational purposes**.
