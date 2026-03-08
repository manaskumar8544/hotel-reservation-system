# Hotel Reservation Application

A **Java-based Command Line Hotel Reservation System** that allows customers to create accounts, search available rooms, and make reservations.
The application also provides **admin functionality** to manage rooms, customers, and reservations.

This project demonstrates **Object-Oriented Programming (OOP)**, **Layered Architecture**, and the **Java Collections Framework**.

---

# 🚀 Features

## Customer Features

* Create a new account
* Search for available rooms
* Book a room
* View personal reservations

## Admin Features

* View all customers
* View all rooms
* View all reservations
* Add new rooms to the system

---

# 🏗️ Project Architecture

The application follows a **layered architecture** used in enterprise software.

```
UI Layer
   ↓
API Layer
   ↓
Service Layer
   ↓
Model Layer
```

### UI Layer

Handles user interaction via the command line.

Classes:

```
Main.java
MainMenu.java
AdminMenu.java
```

---

### API Layer

Acts as a bridge between the UI and the Service layer.

Classes:

```
HotelResource.java
AdminResource.java
```

---

### Service Layer

Contains business logic and manages application data.

Classes:

```
CustomerService.java
ReservationService.java
```

---

### Model Layer

Contains the core domain objects.

Classes:

```
Customer.java
IRoom.java
Room.java
FreeRoom.java
Reservation.java
RoomType.java
```

---

# 📂 Project Structure

```
hotel-reservation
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
* Java Collections (Map, List)
* Object-Oriented Programming
* Command Line Interface (CLI)

---

# ▶️ How to Run the Project

1. Open the project in **IntelliJ IDEA**

2. Navigate to:

```
src/ui/Main.java
```

3. Run the `main()` method.

---

# 🖥️ Application Menu

When the program starts, the following menu appears:

```
Main Menu

1. Find and reserve a room
2. See my reservations
3. Create an account
4. Admin
5. Exit
```

---

# 📋 Example Usage

### Step 1 – Create Account

```
3
Enter Email:
user@gmail.com

Enter First Name:
John

Enter Last Name:
Doe
```

Output

```
Account created successfully
```

---

### Step 2 – Add Room (Admin)

```
4  → Admin Menu
4  → Add Room
```

Example input:

```
Room Number: 101
Price: 200
Room Type: SINGLE
```

---

### Step 3 – Search Room

```
1 → Find and reserve a room
```

Example:

```
Enter check-in date: 2026-12-23
Enter check-out date: 2026-12-25
```

Available rooms will be displayed.

---

### Step 4 – Book Room

Select room number and provide email.

```
Reservation successful!
```

---

# 🔑 Key Concepts Demonstrated

This project demonstrates the following programming concepts:

* Object-Oriented Programming
* Encapsulation
* Interfaces
* Inheritance
* Polymorphism
* Singleton Design Pattern
* Collections Framework
* Exception Handling
* Layered Architecture
* CLI Application Design

---

# 🧠 System Flow

```
User
 ↓
Main Menu
 ↓
HotelResource (API)
 ↓
ReservationService / CustomerService
 ↓
Model Objects
```

---

# 👨‍💻 Author

Manas

---

# 📜 License

This project is created for **educational purposes**.
