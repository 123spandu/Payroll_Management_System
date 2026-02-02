# 💼 Payroll Management System (Java Swing)

A complete **Payroll Management System** built using **Java Swing**, showcasing strong **Object-Oriented Programming (OOP)** principles with an interactive **Graphical User Interface (GUI)**.  
The application allows users to manage different categories of employees and automatically calculates their salaries based on predefined rules.

---

## 📌 Project Description

This project is a desktop-based payroll application developed in Java using Swing.  
It supports multiple employee categories such as Full-Time, Part-Time, Contract, and Intern employees.  
The system allows users to **add, update, view, and manage employee details**, while calculating salaries dynamically using polymorphism.

This project is ideal for:
- Java OOP practice
- College mini-projects
- Demonstrating GUI-based application development
- GitHub portfolio projects

---

## ✨ Key Features

- ➕ Add new employee records
- 🔄 Update existing employee details using Employee ID
- 👀 View all employees grouped by category
- 💰 Automatic salary calculation
- 🧹 Clear input fields instantly
- 🖥️ Clean and interactive Java Swing dashboard
- 📊 Categorized employee display

---

## 👨‍💼 Employee Categories Supported

- Full-Time Employee
- Part-Time Employee
- Contract Employee
- Intern Employee

---

## 🧠 OOP Concepts Implemented

- **Interface** – `Employee`
- **Abstract Class** – `AbstractEmployee`
- **Inheritance**
- **Method Overriding**
- **Polymorphism**
- **Encapsulation**
- **Modular Design**

---

## 🏗️ Project Structure

PayrollSwingApp.java
│
├── Employee (Interface)
├── AbstractEmployee (Abstract Class)
│
├── FullTimeEmployee
├── PartTimeEmployee
├── ContractEmployee
├── InternEmployee
│
└── PayrollSwingApp (Main Swing GUI Application)


---

## 🧮 Salary Calculation Logic

| Employee Type  | Salary Calculation |
|---------------|-------------------|
| Full-Time     | Base Salary + (Days Worked × 300) |
| Part-Time     | Hours Worked × 250 |
| Contract      | Fixed Base Salary |
| Intern        | Days Worked × 500 |

---

## 🖥️ User Interface Overview

### 🔹 Left Panel – Employee Form
- Employee ID
- Name
- Department
- Base Salary
- Hours Worked
- Days Worked
- Employee Type (Dropdown)
- Buttons:
  - Add
  - Update
  - View All
  - Clear

### 🔹 Right Panel – Output Display
- Displays employee details
- Categorized by employee type
- Shows calculated salary in ₹ (INR)

---

## ⚙️ How to Run the Project

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/your-username/your-repository-name.git

2️⃣ Open the Project

Open the project in any Java-supported IDE:

IntelliJ IDEA

Eclipse

NetBeans

3️⃣ Compile & Run

Run the file:

PayrollSwingApp.java


The Payroll Management Dashboard will open in a new window.

🛠️ System Requirements

Java JDK 8 or above

Any Java IDE

Windows / macOS / Linux

No external libraries required