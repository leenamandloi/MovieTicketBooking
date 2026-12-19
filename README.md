# 🎬 Online Movie Ticket Booking System

A web-based movie ticket booking application developed using **Java, JSP, Servlets, JDBC, and MySQL**. Users can register, log in, book movie tickets, and view booking details.

## 🚀 Features
- User Registration and Login
- Movie Ticket Booking
- Silver, Gold, and Platinum Seat Categories
- Automatic Ticket Price Calculation
- Booking Confirmation
- View All Bookings
- Session Management and Logout

## 🛠️ Technologies Used
- Java
- JSP & Servlets
- JDBC
- MySQL
- HTML & CSS
- Apache Tomcat 9
- Eclipse IDE

## 🗄️ Database
**Database Name:** `MovieTicketDB`

Tables:
- `users` – Stores user details.
- `movies` – Stores movie names and ticket prices.
- `bookings` – Stores booking information and total amounts.

## 💺 Seat Pricing

| Category | Multiplier |
|---|---:|
| Silver | 1.0x |
| Gold | 1.25x |
| Platinum | 1.5x |

**Total Amount = Ticket Price × Seat Multiplier × Number of Tickets**

## ⚙️ Setup Instructions

1. Clone the repository:
   ```bash
   git clone https://github.com/leenamandloi/MovieTicketBooking.git
   ```
2. Create a MySQL database named `MovieTicketDB`.
3. Create the `users`, `movies`, and `bookings` tables.
4. Insert sample movie records.
5. Configure MySQL credentials in `DBConnection.java`.
6. Import the project into Eclipse.
7. Configure Apache Tomcat 9 and run the project.

**Application URL:**
```text
http://localhost:8080/MovieTicketBooking/login.html
```

## 🔄 Application Workflow

Register → Login → Dashboard → Book Tickets → Booking Confirmation → View Bookings → Logout

## 👩‍💻 Author

**Leena**

GitHub: [leenamandloi](https://github.com/leenamandloi)

---

⭐ If you like this project, don't forget to give it a star!
