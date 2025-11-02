# 🧩 Business Continuity and Disaster Recovery Management System  
### GUI-Based MySQL Database Application (Java Swing)

---

## 📘 Abstract

In today’s fast-paced digital environment, unexpected disruptions such as data loss, hardware failure, or natural disasters can halt business operations.  
This project — **Business Continuity and Disaster Recovery Management System** — is designed to help organizations prepare for such events.  

It provides a **GUI-based database management system** built using **Java Swing** and connected to a **MySQL database**, allowing users to manage information related to:

- Business Processes  
- Resources  
- Recovery Sites  
- Data Backups  
- Incidents  
- Plans  

The interface offers a modern, light-blue themed design with **tabbed navigation**, enabling easy access and management of all entities in one window.

---

## ⚙️ Key Features

- 🖥️ **GUI in Java Swing** – modern and minimal, built for clarity.  
- 🧩 **Tabbed Interface** – each database entity is accessible via its own tab.  
- 💾 **CRUD Operations** – perform **Insert** and **Delete (selected row)** operations.  
- 🔄 **Refresh All Tabs** – one click to reload all data from the database.  
- 🧠 **Dynamic Fields** – input fields automatically adapt to the table’s schema.  
- 🌈 **Aesthetic Design** – light blue background, styled buttons, and icons for user appeal.  

---

## 🗄️ Database Setup

Create a MySQL database named `drbcp` and use the following SQL commands:

```sql
CREATE DATABASE drbcp;
USE drbcp;

CREATE TABLE business_process (
    PROCESS_ID INT PRIMARY KEY,
    PROCESS_NAME VARCHAR(100),
    PRIORITY_LEVEL VARCHAR(50),
    ESTIMATED_RECOVERY_TIME VARCHAR(50)
);

CREATE TABLE resource (
    RESOURCE_ID INT PRIMARY KEY,
    RESOURCE_TYPE VARCHAR(100),
    RESOURCE_NAME VARCHAR(100),
    QUANTITY_AVAILABLE INT,
    LOCATION_DETAILS VARCHAR(255)
);

CREATE TABLE recovery_site (
    SITE_ID INT PRIMARY KEY,
    SITE_NAME VARCHAR(100),
    LOCATION VARCHAR(100),
    CAPACITY INT,
    CONTACT_INFO VARCHAR(255)
);

CREATE TABLE data_backup (
    DATA_ID INT PRIMARY KEY,
    TYPE VARCHAR(50),
    LOCATION VARCHAR(100),
    LAST_BACKUP_DATE DATE,
    DATA_VOLUME VARCHAR(50)
);

CREATE TABLE incident (
    INCIDENT_ID INT PRIMARY KEY,
    TYPE VARCHAR(100),
    IMPACT_LEVEL VARCHAR(50),
    DATE DATE,
    SHORT_DESC VARCHAR(255),
    LONG_DESC TEXT
);

CREATE TABLE plan (
    PLAN_ID INT PRIMARY KEY,
    PLAN_TYPE VARCHAR(100),
    DESCRIPTION TEXT,
    APPROVAL_DATE DATE,
    REVIEW_DATE DATE
);
```

---

## 💡 Dummy Data Example

```sql
INSERT INTO business_process VALUES (1, 'Payment Gateway', 'High', '4 hours');
INSERT INTO resource VALUES (101, 'Server', 'Backup Server', 2, 'Data Center A');
INSERT INTO recovery_site VALUES (201, 'Site A', 'Mumbai', 50, 'contact@sitea.com');
INSERT INTO data_backup VALUES (301, 'Full', 'Mumbai', '2025-10-01', '120GB');
INSERT INTO incident VALUES (401, 'Power Failure', 'High', '2025-10-05', 'Outage', 'Power outage caused downtime.');
INSERT INTO plan VALUES (501, 'Emergency', 'Switch to backup servers', '2025-10-07', '2025-11-01');
```

---

## 🧰 Technologies Used

| Component | Technology |
|------------|-------------|
| Language | Java |
| GUI | Java Swing |
| Database | MySQL (Workbench) |
| Connector | MySQL Connector/J |
| Driver Type | JDBC (Type 4) |

---

## 🪄 Setup Instructions

1. **Install MySQL Server** and **MySQL Workbench**  
2. **Create database** using the above SQL queries  
3. **Download and add MySQL Connector/J**  
   - Path Example:  
     ```
     D:\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar
     ```
   - Compile using:  
     ```
     javac -cp .;"D:\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar" UI_Swing.java DBConnection.java
     ```
   - Run using:  
     ```
     java -cp .;"D:\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar" UI_Swing
     ```

4. **Ensure MySQL service is running**
5. Launch the application and start managing data via GUI

---

## 🧮 Files Included

| File Name | Purpose |
|------------|----------|
| `UI_Swing.java` | Main GUI file |
| `DBConnection.java` | Handles database connection |
| `README.md` | Project documentation |
| `drbcp.sql` | Database creation & dummy data script |

---

## 📊 System Flow Overview

1. **User opens GUI** → Tabs load each table’s data  
2. **Insert new record** → Adds entry to MySQL  
3. **Select & Delete** → Removes specific record from table  
4. **Refresh** → Reloads live data across all tabs  

---

## 📋 Conclusion

This project demonstrates how **Database Systems** and **Disaster Recovery Planning** can be integrated into a single, user-friendly platform.  
The system helps visualize how data regarding **business processes, assets, and recovery plans** can be centrally managed.  
It also strengthens conceptual understanding of **Java Swing GUI**, **MySQL integration**, and **JDBC** — key components in real-world software development.
