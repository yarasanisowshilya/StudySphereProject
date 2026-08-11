# Highlight Saver Chrome Extension

## Overview

Highlight Saver is a Chrome Extension that allows users to save highlighted text from any webpage securely. Users can register, log in, capture highlights, manage them, and export their saved highlights as PDF or Word documents.

The project consists of a Spring Boot REST API backend and a Chrome Extension frontend.

---

## Features

### User Authentication

- User Registration
- User Login using JWT Authentication
- Secure Password Encryption (BCrypt)
- Forgot Password
- Reset Password via Email
- Logout

### Highlight Management

- Capture highlighted text from any webpage
- Save highlights
- View saved highlights
- Delete highlights

### Export

- Export highlights as PDF
- Export highlights as Microsoft Word (.docx)

---

## Technologies Used

### Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- MySQL
- Maven
- Java Mail Sender
- OpenPDF
- Apache POI

### Frontend

- HTML
- CSS
- JavaScript
- Chrome Extension (Manifest V3)

---

## Project Architecture

```
Chrome Extension
        │
        │ REST API (JWT)
        ▼
Spring Boot Backend
        │
        ▼
MySQL Database
```

---

## Project Structure

```
HighlightBackend/

│
├── controller
├── service
│     ├── interfaces
│     └── impl
├── repository
├── entity
├── dto
├── security
├── exception
├── config
└── resources

HighlightExtension/

│
├── manifest.json
├── popup.html
├── popup.js
├── content.js
├── background.js
├── styles.css
└── icons
```

---

## Database Tables

### User

- id
- name
- email
- password

### Highlight

- id
- highlightedText
- pageTitle
- pageUrl
- createdAt
- user_id

### PasswordResetToken

- id
- token
- expiryTime
- user_id

---

## API Endpoints

### Authentication

| Method | Endpoint |
|---------|----------|
| POST | /api/auth/register |
| POST | /api/auth/login |
| POST | /api/auth/forgot-password |
| POST | /api/auth/reset-password |

---

### Highlights

| Method | Endpoint |
|---------|----------|
| POST | /api/highlights |
| GET | /api/highlights |
| DELETE | /api/highlights/{id} |

---

### Export

| Method | Endpoint |
|---------|----------|
| GET | /api/highlights/export/pdf |
| GET | /api/highlights/export/word |

---



### Backend

1. Open project in IntelliJ IDEA.

2. Configure MySQL.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/highlightdb
spring.datasource.username=root
spring.datasource.password=your_password
```

3. Configure Gmail SMTP.

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

4. Run the Spring Boot application.

Server runs on:

```
http://localhost:8081
```

---

### Chrome Extension

1. Open Chrome.

2. Go to:

```
chrome://extensions
```

3. Enable Developer Mode.

4. Click

```
Load Unpacked
```

5. Select the HighlightExtension folder.

6. Reload the extension whenever changes are made.

---

## Security

- BCrypt Password Encryption
- JWT Authentication
- Spring Security
- Protected REST APIs
- User-specific highlight access

---

## Screenshots

Add screenshots of:

- Login Page
- Registration Page
- Forgot Password
- Save Highlight
- View Highlights
- Export PDF
- Export Word

---

## Future Enhancements

- Search Highlights
- Highlight Categories
- Tags
- Notes
- Dark Mode
- Cloud Synchronization
- AI Summary of Highlights
- Export to Excel

---

## Author

**Yarasani Sowshilya**

Bachelor of Technology (B.Tech)

Department of Computer Science

---

## License

This project is developed for educational purposes.