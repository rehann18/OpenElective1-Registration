# Open Elective Course Registration System

A full-stack Java web portal engineered to manage and streamline college open elective allocations, course registrations, and student enrollments.

---

## Key Features

* **Student Authentication:** Secure session-based authentication for students to access the elective portal.
* **Dynamic Course Catalog:** View real-time course descriptions, departments, and seat limits.
* **Instant Seat Allocation:** Prevents double-registration and manages capacity limits reliably.
* **Database Persistence:** Transactional data operations handled through MySQL.

---

## Tech Stack

* **Language:** Java 17
* **Framework:** Spring Framework (Spring MVC / JDBC)
* **Web Server:** Apache Tomcat 10.1
* **Database:** MySQL
* **Frontend:** JSP (JavaServer Pages), HTML5, CSS3, JavaScript
* **Build Tool:** Apache Maven

---

## Application Walkthrough

### 1. Student Authentication & Login
<!-- Upload login screenshot here -->
<img width="1920" height="1020" alt="application" src="https://github.com/user-attachments/assets/ebd4fe5e-1dbc-49ab-9c0b-5ae280782c6c" />



<img width="1920" height="1020" alt="login" src="https://github.com/user-attachments/assets/0035402f-560c-4534-8176-b2c38c5d89a7" />

### 2. Home Page & Dashboard

<img width="1920" height="1020" alt="dashboard" src="https://github.com/user-attachments/assets/a02bf5f7-9db7-42d5-bb3f-cc3b33c009a0" />

### 3. Available Elective Selection & Allotment
<!-- Upload course selection screenshot here -->
<img width="1920" height="1020" alt="coursetable" src="https://github.com/user-attachments/assets/ee1ee707-84b9-4159-8c79-51b13622b748" />

### 4. Course Details
<img width="1920" height="1020" alt="coursedetails" src="https://github.com/user-attachments/assets/e38da598-f8f3-4fb1-b62a-4abef95ef257" />

### 5. Registration Status & Confirmation
<!-- Upload confirmation screenshot here -->
<img width="1920" height="1020" alt="registration" src="https://github.com/user-attachments/assets/d08e7d4e-03ba-4023-bfb1-1f730a1e6545" />

---

## Database Architecture

The relational MySQL database schema includes:
* `students` / `users`: Stores roll numbers, authentication credentials, and academic departments.
* `electives` / `courses`: Tracks course codes, course titles, offering departments, and maximum seat limits.
* `registrations`: Maps enrolled student IDs to selected course codes with registration timestamps.

---

## Local Setup & Installation

### Prerequisites
* JDK 17 or higher
* Apache Tomcat 10.1+
* MySQL Server & MySQL Workbench
* Git & Maven

### Running Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/rehann18/OpenElective1-Registration.git](https://github.com/rehann18/OpenElective1-Registration.git)
