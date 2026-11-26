# 🎓 EduSphere - School Management System
## Full-Stack Backend & Integration Guide (Spring Boot + MySQL)

Welcome to the **EduSphere School Management System**! This guide details everything you need to run, test, and develop your full-stack school management system with **Spring Boot** and **MySQL**.

---

### 1. 🔍 Project Analysis & Issues Identified

Before our enhancements, your project had several critical blockers preventing it from being workable with Spring Boot and MySQL:

| # | Issue Identified | Problem Cause | How We Resolved It |
|---|------------------|---------------|-------------------|
| **1** | **Invalid Spring Boot Version** | `pom.xml` specified `<version>4.1.1</version>`. Spring Boot 4 does not exist. | Updated parent to official stable **Spring Boot 3.3.4** (compatible with Java 17, 21, and 24). |
| **2** | **Broken Maven Dependencies** | Starters like `spring-boot-starter-webmvc` and `spring-boot-starter-*-test` do not exist in Maven Central. | Replaced with official `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, and `spring-boot-starter-test`. |
| **3** | **Missing Backend Modules** | The backend only had a basic `Student` entity. The remaining 12 modules from your frontend were completely absent. | Built full **Entities, Repositories, Services, and Controllers** for: Users/Auth, Teachers, Classes, Subjects, Attendance, Fees, Homework, Results, Notices, Library, Timetable, Salaries, Settings, and Dashboard Analytics. |
| **4** | **Frontend-Backend Field Mismatch** | `Student` entity expected `firstName`/`lastName`, `admissionNumber`, etc., but frontend was looking for `name`, `admission`, `roll`, `phone`, `email`. | Added Jackson `@JsonProperty` mappings and smart getters/setters so both frontend formats and backend database columns match seamlessly. |
| **5** | **Frontend Static Storage Lock** | All 62 HTML pages were saving data only to browser `localStorage` with hardcoded arrays. | Created a seamless **API Integration Bridge** (`api.js` & `app.js`). It automatically syncs live MySQL data on page load, authenticates against MySQL, and intercepts form submits to persist directly to Spring Boot REST APIs. |
| **6** | **Nested Folder Confusion** | The project had an accidental triple nesting: `Backend/backend/backend`. | Reorganized so that `Backend/` directly contains `pom.xml`, `mvnw`, and `src/`, allowing any IDE to open it in 1 click. |

---

### 2. 🗄️ Database Setup (MySQL)

#### Option A: Automatic Creation (Zero Setup)
The tracked `application.properties` contains the connection settings but no database password. To configure your local MySQL password, create `Backend/application-local.properties`:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```
This local file is ignored by Git. Alternatively, set the `DB_PASSWORD` environment variable. With MySQL running and the correct local password configured, Hibernate will automatically create the `edusphere` database and tables when Spring Boot starts.

#### Option B: Manual SQL Execution
If you prefer to review or execute the SQL schema yourself, a complete `database.sql` script is provided in the project root:
1. Open **MySQL Workbench** or MySQL CLI.
2. Run the script:
   ```sql
   source /path/to/database.sql;
   ```
   *(Or copy-paste the contents of `database.sql` into MySQL Workbench and click Execute)*.

> **Note:** Keep your MySQL password in `Backend/application-local.properties` or in the `DB_PASSWORD` environment variable. Do not add it to the tracked `application.properties`.

---

### 3. 🚀 How to Run the Spring Boot Backend

#### Using Terminal / Command Prompt:
1. Open terminal in the `Backend` directory:
   ```bash
   cd "School Management System/Backend"
   ```
2. Run the Maven wrapper:
   - **Windows:**
     ```cmd
     mvnw.cmd spring-boot:run
     ```
   - **macOS / Linux:**
     ```bash
     ./mvnw spring-boot:run
     ```
   *(Or if you have Maven installed globally: `mvn spring-boot:run`)*.

#### Using an IDE (IntelliJ IDEA / Eclipse / VS Code):
1. In IntelliJ or VS Code, select **Open Folder** and choose `School Management System/Backend`.
2. Locate `BackendApplication.java` inside `src/main/java/com/school/backend/BackendApplication.java`.
3. Click the green **Run ▶** button.

Once started, the backend runs on:
👉 **`http://localhost:8080`**

On first launch, `DataLoader.java` seeds sample classes, teachers, students, subjects, notices, and books. It does not create user accounts or default passwords. Provision authorized accounts through a trusted, private setup process before signing in.

---

### 4. 🌐 How to Run the Frontend

1. Navigate to the `Frontend` folder:
   `School Management System/Frontend/index.html`
2. You can open `index.html` in:
   - **VS Code Live Server extension** (Right-click `index.html` -> *Open with Live Server*).
   - Any local web server (e.g. `npx serve Frontend` or Python: `python -m http.server 3000`).
   - Or directly double-click `index.html` in your browser.
3. You will notice a status indicator at the bottom-right corner:
   - 🟢 **`Spring Boot + MySQL Live`**: The frontend is communicating with your backend!
   - 🟡 **`Local Mode (Backend Offline)`**: If your backend is stopped, the website gracefully falls back to browser storage so nothing breaks.

---

### 5. 🔑 User Accounts

No default credentials are included. Create and manage accounts only in a trusted, private environment.

---

### 6. 📡 REST API Reference

All endpoints support standard CORS and JSON payloads:

#### 🔐 Authentication & Users (`/api/auth`)
- `POST /api/auth/login` - Authenticate user credentials against MySQL
- `GET /api/auth/users` - List all system accounts
- `POST /api/auth/register` - Create a new user account
- `POST /api/auth/change-password` - Update password

#### 👨‍🎓 Students (`/api/students`)
- `GET /api/students` - Get all student records
- `GET /api/students/{id}` - Get student by ID
- `POST /api/students` - Add new student (auto-generates roll & saves to MySQL)
- `PUT /api/students/{id}` - Update student record
- `DELETE /api/students/{id}` - Delete student

#### 👩‍🏫 Teachers (`/api/teachers`)
- `GET /api/teachers` - Get all teachers
- `POST /api/teachers` - Add new teacher
- `PUT /api/teachers/{id}` - Update teacher
- `DELETE /api/teachers/{id}` - Delete teacher

#### 🏫 Classes & Subjects (`/api/classes`, `/api/subjects`)
- `GET /api/classes` & `POST /api/classes` - Manage classes and sections
- `GET /api/subjects` & `POST /api/subjects` - Manage subject curriculum

#### 📅 Attendance (`/api/attendance`)
- `GET /api/attendance?date=YYYY-MM-DD&className=10-A` - Fetch daily attendance
- `POST /api/attendance` - Record single student attendance
- `POST /api/attendance/batch` - Save bulk class attendance

#### 💰 Fees & Payments (`/api/fees`)
- `GET /api/fees` - View all student fee accounts
- `POST /api/fees` - Assign fees
- `POST /api/fees/pay` - Record payment & generate receipt
- `GET /api/fees/payments` - Transaction history

#### 📚 Library (`/api/library`)
- `GET /api/library/books` & `POST /api/library/books` - Book inventory
- `POST /api/library/issue` - Issue book to student/teacher
- `POST /api/library/return/{id}` - Process book return
- `GET /api/library/fines` - Track library overdue fines

#### 📢 Notices (`/api/notices`)
- `GET /api/notices` & `POST /api/notices` - School-wide announcements

#### 📊 Dashboard Summary (`/api/dashboard/stats`)
- `GET /api/dashboard/stats` - Real-time counts for students, teachers, classes, books, fee collections, and active notices.
