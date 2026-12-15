# Login Authentication System

A responsive Java 21 and Spring Boot web application for account registration, login, and logout. It stores users in MySQL and hashes passwords with BCrypt.

## Features

- Register with full name, email, username, password, and password confirmation
- Sign in with username or email
- Session-protected dashboard and CSRF-protected logout
- Duplicate email and username validation
- Responsive HTML, CSS, and JavaScript frontend rendered with Thymeleaf
- H2-backed automated tests that do not require a running MySQL server

## Requirements

- Java JDK 21
- MySQL Server 8.4 or compatible
- Visual Studio Code (optional)

The Maven Wrapper is included, so a separate Maven installation is not required.

## Configure MySQL

1. Start MySQL and run `database/schema.sql` using a local MySQL administrator account.
2. Create a restricted application account and grant it access to `login_auth_system`:

   ```sql
   CREATE USER 'loginapp'@'localhost' IDENTIFIED BY 'choose-a-unique-local-password';
   GRANT ALL PRIVILEGES ON login_auth_system.* TO 'loginapp'@'localhost';
   ```

3. Copy `.env.example` to `.env`, then set `DB_PASSWORD` to the password you chose. Keep `.env` private; it is ignored by Git.

The default JDBC URL uses `127.0.0.1:3307`. Change `DB_URL` in `.env` if your MySQL server uses another port.

## Run and test

From the project directory in PowerShell:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The login and registration pages are public; `/dashboard` requires a valid session.

## Project layout

- `src/main/java`: Spring Boot application, web controllers, security, services, entity, and repository
- `src/main/resources/templates`: Thymeleaf pages
- `src/main/resources/static`: CSS and JavaScript
- `src/test/java`: automated authentication flow tests using H2
- `database/schema.sql`: MySQL database and users table
- `docs`: report, presentation, and screenshots
