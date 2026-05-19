# 🏫 Nexus Academic Management System

[![Project Status: Active](https://img.shields.io/badge/Project-Active-brightgreen.svg)](#)
[![University: UL](https://img.shields.io/badge/University-Limpopo-green.svg)](#)
[![Stack](https://img.shields.io/badge/Stack-Java%20%7C%20C%2B%2B%20%7C%20SQL-blue.svg)](#)

## 📖 Overview
The **Nexus Academic Management System** is a modular, high-performance administrative suite designed for modern educational institutions. This project utilizes custom-built data structures and a decoupled backend architecture to manage student lifecycles, resource logistics, and academic reporting with zero overhead.

---

## 👥 Project Task Allocations
The development was structured into five specialized groups, each responsible for a critical pillar of the system's infrastructure.

| Group | Functional Domain | Technical Responsibilities |
| :--- | :--- | :--- |
| **Group 1** | **Student Records** | Implementation of student profile management and real-time record synchronization using the core `Student` class. |
| **Group 2** | **Hostel Hub & Support** | Managing room allocation logic and the Help Desk ticket queueing system. |
| **Group 3** | **Library & Events** | Development of the **LIFO-based** book return stack and campus event registration protocols. |
| **Group 4** | **Data Structures Engine** | Engineering custom, generic **`ArrayList`** and **`LinkedList`** implementations to replace standard library dependencies. |
| **Group 5** | **System Architecture** | **Lead Architect:** Core `Manager` logic, security protocols, system integration, and class definitions. |

---

## 🛠️ Technical Powerhouse
* **Decoupled Logic:** The system separates "Academic Services" from the "User Interface," allowing for seamless updates without data corruption.
* **Memory Optimization:** Group 4's custom collection framework ensures that the system handles memory allocation specifically for the academic data types used.
* **Security First:** Integrated multi-role authentication layers developed by Group 5 to ensure data privacy between students and administration.

---

## ✨ Key Functionalities
* **📂 Student Management:** Full CRUD operations for academic history and enrollment.
* **📚 Library Nexus:** A specialized stack-based system for managing resource circulation.
* **🏨 Hostel Allocation:** Automated vacancy tracking and room assignment logic.
* **🎫 Help Desk:** A priority-based queue for addressing student queries and administrative tickets.

---

## 🚀 Installation & Local Setup

1. **Clone the Engine:**
   ```bash
   git clone [https://github.com/Marvish25/School-Management-System.git](https://github.com/Marvish25/School-Management-System.git)
   cd School-Management-System
