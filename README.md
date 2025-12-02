Online Market Place System
A Java-based online marketplace system for buying and selling products. This system is designed for scalability and ease of use, supporting both customers and administrators.

Features
User Management

Customer registration and login

Admin authentication and dashboard access

Product Management

Add, edit, delete, and view products

Shopping Cart

Add products to cart

Update quantity and remove items

View cart and calculate total cost

Order Management

Place orders and view order history

Admin can view, update, and manage order statuses (pending, shipped, delivered)

Admin Panel

View all products, customers, and orders

Manage inventory and update product details

System Architecture
Frontend: Console-based

Backend: Java (Core Java, JDBC)​

Database: MySQL (for storing products, users, orders, and cart details)​​

Security: Secure login, password hashing, and session management

Project Structure
Admin Module

Admin login and dashboard

Product management (add/edit/delete)

Order management and reporting

Customer Module

User registration and login

Browse and search products

Shopping cart and checkout

View order history

Database

Tables: Admin, User, Product, Cart, Orders

Relationships: Foreign keys for linking users to carts and orders

Installation & Setup
Clone the repository:

text
git clone https://github.com/devpriya71/Online-Market-Place-System.git
Import the project into your preferred IDE (Eclipse, IntelliJ, etc.).

Set up the database:

Create a MySQL database.

Run the provided SQL scripts to initialize tables.

Configure database connection in the application (update connection strings as needed).

Build and run the application.

Usage
Run the application server.

Access the admin panel for product and order management.

Register or log in as a customer to browse, add to cart, and place orders.

Technologies Used
Java (Core Java, JDBC, Servlets, JDK, JRE)

MySQL
