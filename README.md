# 💰 Spending Tracker

### 𝐁𝐲 𝐀𝐫𝐩𝐢𝐭𝐚 𝐏𝐚𝐭𝐢𝐥 — 𝐅𝐢𝐧𝐚𝐥-𝐘𝐞𝐚𝐫 𝐄𝐧𝐠𝐢𝐧𝐞𝐞𝐫𝐢𝐧𝐠 𝐒𝐭𝐮𝐝𝐞𝐧𝐭

A Java-based desktop application designed to help users manage, organize, and monitor their daily expenses. It uses Java Swing for its graphical user interface and MySQL for storing expense records.

Users can add expenses, create custom categories, and track their spending through date-wise and category-wise records.

---

## 🚀 Download Application

[⬇️ **Download Spending Tracker v1.0**](https://github.com/Arpita-Patil03/Spending-Tracker/releases/tag/V1.0)

Download the installer and follow the installation instructions to use the desktop application.

---

## ✨ Features

- 💸 **Add New Expenses** — Record daily expenses by entering the category, date, and amount.
- 🗂️ **Category Management** — Create custom expense categories.
- 📅 **Date-Wise Tracking** — View expense records based on dates.
- 📊 **Category-Wise Tracking** — Organize spending according to categories.
- 📈 **Total Spending** — Calculate and display total expenses.
- 🕒 **Recent Spending** — View spending activity from the last 20 days.
- 🖥️ **Desktop Application** — Simple and user-friendly graphical interface.

---

## 🛠️ Tech Stack

**Programming Language**
- Java

**Frontend / GUI**
- Java Swing

**Backend / Database**
- JDBC
- MySQL

**Development Tools**
- NetBeans IDE
- MySQL Workbench

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have the following:

- Java Runtime Environment (JRE) or compatible JDK
- MySQL Server
- MySQL JDBC Driver

### Installation

1. Download `SpendingTrackersetup.exe` from the release link above.
2. Run the installer.
3. Follow the installation instructions.
4. Make sure MySQL Server is installed and running.
5. Configure your database connection.
6. Launch Spending Tracker.

### Database Configuration

1. Open MySQL Workbench.
2. Create a database named `spendingdbb`.
3. Create the required tables using the application's database structure.
4. Configure your MySQL username and password in the local `db.properties` file.
5. Ensure that the database connection is working before using the application.

> **Note:** MySQL Server and the required database setup are necessary. Do not share your actual database credentials publicly.

---

## 🔄 How It Works

1. Launch the Spending Tracker desktop application.
2. Add a new expense by entering the required details.
3. Create expense categories to organize transactions.
4. Expense records are stored in the MySQL database using JDBC.
5. View spending records date-wise and category-wise.
6. Monitor total expenses and recent spending activity.

---

## 📂 Project Structure

    Spending-Tracker/
    │
    ├── src/
    │   ├── db/
    │   │   ├── Dbconnect.java
    │   │   └── db.properties.example
    │   │
    │   └── gui/
    │       ├── SpendingTracker.java
    │       ├── Category.java
    │       ├── ViewSpending.java
    │       └── *.form
    │
    ├── nbproject/
    ├── test/
    ├── build.xml
    ├── manifest.mf
    └── README.md

---

## 🔮 Future Improvements

- [ ] Add monthly and yearly spending reports.
- [ ] Add graphical charts to visualize expenses.
- [ ] Add expense editing and deletion.
- [ ] Add budget management functionality.
- [ ] Export expense reports to PDF or Excel.

---

## 🤝 Contributing

Suggestions and improvements are welcome. Feel free to open an issue or submit a pull request.

---

## 👩‍💻 Developer

**Arpita Patil**

- **GitHub Profile:** [Arpita-Patil03](https://github.com/Arpita-Patil03)
- **Project Repository:** [Spending Tracker](https://github.com/Arpita-Patil03/Spending-Tracker)

---
