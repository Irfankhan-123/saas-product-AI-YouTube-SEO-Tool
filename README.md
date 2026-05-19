# 🚀 AI YouTube SEO SaaS Tool

An advanced AI-powered YouTube SEO and analytics platform built using **Spring Boot, MySQL, HTML, CSS, and JavaScript**.  
This platform helps creators optimize YouTube videos using AI-generated SEO content, analytics, summaries, and channel insights.

---

# 🌟 Project Overview

The **AI YouTube SEO SaaS Tool** is a full-stack web application designed for YouTube creators, marketers, and businesses to improve their video reach and SEO performance using Artificial Intelligence.

The application integrates:

- ✅ YouTube Data API
- ✅ Gemini AI API
- ✅ Spring Boot REST APIs
- ✅ MySQL Authentication System
- ✅ Dynamic Frontend UI

This project demonstrates:

- Backend Development
- REST API Integration
- Database Management
- Authentication Systems
- AI Integration
- SaaS Architecture

---

# 🔥 Key Features

## 🔍 YouTube Video Search
Search YouTube videos instantly using keywords.

### Features
- Real-time video search
- Video metadata fetching
- Thumbnail extraction
- Video links

---

## 🤖 AI SEO Generator
Generate optimized:

- SEO Titles
- Video Descriptions
- Tags
- Content Suggestions

using **Gemini AI**.

---

## 📊 Channel Analyzer
Analyze YouTube channels and fetch:

- Channel statistics
- Subscriber insights
- Video performance
- Content overview

---

## 🎬 Video Analyzer
Analyze any YouTube video URL.

### Includes:
- Video metadata
- Statistics
- SEO insights
- Thumbnail preview

---

## 📝 AI Video Summary
Generate AI-powered summaries for YouTube videos.

Useful for:
- Educational videos
- Podcasts
- Tutorials
- Content research

---

## 🔐 Authentication System
Secure Login & Signup system integrated with MySQL.

### Features
- User registration
- User login
- Database authentication
- Persistent user storage

---

## 🗄️ MySQL Database Integration
User data stored securely using MySQL.

### Database Features
- User authentication
- Data persistence
- Relational database structure
- JPA/Hibernate integration

---

# 🛠️ Tech Stack

# 💻 Backend

| Technology | Purpose |
|---|---|
| Java | Core Backend Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| Maven | Dependency Management |
| MySQL | Database |

---

# 🎨 Frontend

| Technology | Purpose |
|---|---|
| HTML5 | Structure |
| CSS3 | Styling |
| JavaScript | Dynamic Functionality |

---

# 🔗 APIs Used

| API | Purpose |
|---|---|
| YouTube Data API | Fetch YouTube data |
| Gemini AI API | AI content generation |

---

# 📂 Project Structure

```bash
src/
├── main/
│   ├── java/com/YouTubeTools/
│   │
│   ├── controller/
│   │   └── REST Controllers
│   │
│   ├── service/
│   │   └── Business Logic
│   │
│   ├── auth/
│   │   ├── Authentication Logic
│   │   ├── Login System
│   │   └── Signup System
│   │
│   ├── repository/
│   │   └── Database Repositories
│   │
│   ├── entity/
│   │   └── Database Entities
│   │
│   └── YouTubeToolsApplication.java
│
└── resources/
    ├── static/
    │   ├── HTML
    │   ├── CSS
    │   └── JavaScript
    │
    └── application.properties
```

---

# ⚙️ Installation & Setup

# 1️⃣ Clone Repository

```bash
git clone https://github.com/Irfankhan-123/saas-product-AI-YouTube-SEO-Tool.git
```

---

# 2️⃣ Open Project

Open project in:

- VS Code
- IntelliJ IDEA
- Eclipse

---

# 3️⃣ Configure MySQL

Create database in MySQL:

```sql
CREATE DATABASE ytseostudio;
```

---

# 4️⃣ Configure `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ytseostudio
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

youtube.api.key=YOUR_YOUTUBE_API_KEY
gemini.api.key=YOUR_GEMINI_API_KEY
```

---

# 5️⃣ Install Dependencies

```bash
mvn clean install
```

---

# 6️⃣ Run Project

Run Spring Boot application:

```bash
mvn spring-boot:run
```

OR run:

```text
YouTubeToolsApplication.java
```

---

# 🌐 Local Server

Application runs on:

```text
http://localhost:8080/
```

---

# 🔐 Authentication APIs

# Register User

```http
POST /auth/register
```

### Request Body

```json
{
  "name": "Irfan Khan",
  "email": "irfan@gmail.com",
  "password": "123456"
}
```

---

# Login User

```http
GET /auth/login
```

### Example

```http
/auth/login?email=irfan@gmail.com&password=123456
```

---

# 📹 YouTube APIs

# Search Videos

```http
GET /api/search?keyword=java
```

---

# Get Thumbnail

```http
GET /api/thumbnail?url=VIDEO_URL
```

---

# Video Analyzer

```http
GET /api/video?url=VIDEO_URL
```

---

# AI Summary

```http
GET /api/summary?url=VIDEO_URL
```

---

# Channel Analyzer

```http
GET /api/channel?url=CHANNEL_URL
```

---

# 🤖 AI APIs

# AI SEO Generator

```http
POST /api/ai
```

### Request Body

```json
{
  "text": "Generate SEO title for Java tutorial"
}
```

---

# 🧠 Concepts Used

- REST APIs
- MVC Architecture
- Dependency Injection
- Database Connectivity
- JPA & Hibernate
- API Integration
- Authentication Systems
- JSON Handling
- SaaS Architecture

---

# 🚀 Future Improvements

- JWT Authentication
- OAuth Login
- AI Thumbnail Generator
- SEO Scoring System
- Subscription Plans
- Dashboard Analytics
- Video Ranking Insights
- Deployment Support

---

# 📸 Screenshots

Add project screenshots here.

Example:
- Home Page
- Login Page
- Dashboard
- AI Generator
- Channel Analyzer

---

# 📈 Learning Outcomes

This project helped in learning:

- Full Stack Development
- Spring Boot Backend Development
- API Integration
- MySQL Database Management
- Authentication Systems
- SaaS Product Architecture
- AI Integration

---

# 👨‍💻 Author

# Irfan Khan

### Web Developer | Java Backend Developer

📍 Bhopal, India

---

# 🔗 Links

## GitHub

https://github.com/Irfankhan-123

---

## LinkedIn

https://www.linkedin.com/in/irfan-khan-8790562b8

---

# ⭐ Support

If you like this project:

- ⭐ Star the repository
- 🍴 Fork the project
- 🛠️ Contribute improvements

---

# 📜 License

This project is created for:

- Educational Purposes
- Learning
- Portfolio Showcase
- SaaS Development Practice

---
