
# SQL Employee Management System App

A Java console application that manages employee records using **SQL and JDBC**, allowing users to perform basic operations such as adding, updating, deleting, and viewing employee information stored in a database. ([GitHub][1])

---

## 📌 Project Description

A simple and robust **Employee Management System** written in **Java** with **SQL database integration**, enabling CRUD (Create, Read, Update, Delete) operations on employee data through a command‑line interface.

---

## 🚀 Features

* ✅ Add new employee records
* ✅ Update existing employee details
* ✅ Delete employee records
* ✅ View all employee information
* ✅ Search employees by ID
* ✅ Data stored persistently in SQL database via JDBC ([GitHub][1])

---

## 🧰 Technologies Used

* **Java** — Core application logic
* **JDBC** — Java Database Connectivity for SQL operations
* **MySQL / SQL Server / SQLite** — Backend database
* **SQL queries** — For managing employee records
* **Console UI** — Simple command‑line interaction

---

## 📥 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/lijoraj-p-r/SQLEmployeeManagementSystemAPP
```

### 2. Set Up the Database

Create a database and table using SQL:

```sql
CREATE DATABASE EmployeeDB;

USE EmployeeDB;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE
);
```

Replace table structure as needed based on project schema.

---

## 🛠 How to Run

1. Open the project in your Java IDE (Eclipse, IntelliJ, NetBeans).
2. Add **JDBC driver** to your project (e.g., `mysql-connector-java.jar`).
3. Update the database connection details in the config class.
4. Compile and run the `Main.java` file.

---

## 📎 Sample Interaction

```
Welcome to Employee Management System!
1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Exit
Enter your choice:
```

---

## 🧠 Why This Project Is Useful

This project demonstrates:

✔️ Integration of Java with an SQL database using JDBC
✔️ Practical use of SQL for data storage and retrieval
✔️ Building user‑interactive console applications
✔️ Handling basic employee data management tasks ([GitHub][1])

---

## 💡 Future Enhancements

* Add **login authentication**
* Add **transaction history logging**
* Convert to **GUI application** with Swing or JavaFX
* Implement **report generation and export**
* Add **REST API backend** for modern UI

---

## 📝 Notes

* Ensure your database server is running before starting the app.
* Update connection parameters (URL, username, password) as per your environment.

