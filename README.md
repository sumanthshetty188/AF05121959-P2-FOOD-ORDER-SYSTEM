# 🍕 Online Food Order System

A simple console-based Food Order System built with **Java + JDBC + MySQL**.

---

## 🔧 Features
- View full food menu with prices
- Place an order (choose item + quantity)
- Auto-calculates total for each order
- View complete order history
- Calculate grand total bill

---

## 🗂️ Project Structure
```
FoodOrderSystem/
├── src/
│   ├── Main.java          ← Entry point (menu)
│   ├── DBConnection.java  ← MySQL connection setup
│   └── FoodOrderDAO.java  ← All database operations
├── database.sql           ← Run this in MySQL first
└── README.md
```

---

## ⚙️ How to Set Up & Run

### Step 1 – Set up the Database
1. Open **MySQL Workbench** or **MySQL command line**
2. Run the file `database.sql`:
   ```sql
   source /path/to/database.sql;
   ```

### Step 2 – Download MySQL Connector
- Download `mysql-connector-j-x.x.x.jar` from:  
  https://dev.mysql.com/downloads/connector/j/
- Place the `.jar` in the `src/` folder.

### Step 3 – Compile
```bash
javac -cp .;mysql-connector-j-x.x.x.jar *.java
```
*(On Mac/Linux use `:` instead of `;`)*

### Step 4 – Run
```bash
java -cp .;mysql-connector-j-x.x.x.jar Main
```

---

## 🔑 Database Credentials
Open `DBConnection.java` and update if needed:
```java
private static final String URL      = "jdbc:mysql://localhost:3306/food_order_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "root";
```

---

## 📋 Sample Menu
```
---------- MAIN MENU ----------
1. Show Menu
2. Place Order
3. View All Orders
4. Calculate Total Bill
5. Exit
```
