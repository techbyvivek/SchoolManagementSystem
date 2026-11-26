# 🎓 EduSphere - School Management System

A modern, full-stack School Management System built with:
- **Backend:** Java 17+, Spring Boot 3.3.4, Spring Data JPA, Hibernate, REST APIs
- **Database:** MySQL 8.x
- **Frontend:** HTML5, CSS3, JavaScript (ES6+), Responsive Multi-Portal Architecture

## 🚀 Quick Start
1. Ensure **MySQL** is running locally (default database: `edusphere`, port: `3306`).
2. Set your MySQL password in the ignored local file `Backend/application-local.properties`:
   ```properties
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```
   Alternatively, set the `DB_PASSWORD` environment variable. Do not put database passwords in the tracked `application.properties`.
3. Start the Spring Boot backend:
   ```cmd
   cd Backend
   mvnw.cmd spring-boot:run
   ```
4. Open `Frontend/index.html` in your browser.
5. Sign in with an account provisioned for your school. The project does not create default login accounts.

For detailed setup instructions, troubleshooting, and REST API documentation, see **[SETUP_GUIDE.md](SETUP_GUIDE.md)**.
