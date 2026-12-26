# 🔗 URL Shortener Service

### Spring Boot • Java • PostgreSQL • Redis • Docker • Base62 Encoding • Cache-Aside Pattern

A production-inspired URL Shortener built using **Spring Boot** that converts long URLs into compact, collision-free short links using **Counter + Base62 Encoding**. The application leverages **Redis Cache-Aside Pattern** for faster redirects and **PostgreSQL** for persistent storage while supporting custom aliases, URL validation, and duplicate URL handling.

---

# 📖 Project Overview

This project demonstrates the design and implementation of a scalable URL Shortening service similar to **Bitly** or **TinyURL**.

The application generates unique short codes using a **Counter with Base62 Encoding** strategy, persists URL mappings in PostgreSQL, and caches frequently accessed URLs in Redis to minimize database lookups.

A modern Bootstrap-based web interface is included to simplify testing and demonstrate the application end-to-end.

---

# 🏗️ System Architecture

The application is organized into four logical layers:

- **Presentation Layer**
  - Bootstrap UI
  - REST Controllers

- **Application Layer**
  - URL Service
  - URL Validation
  - Base62 Encoding
  - Business Logic

- **Caching Layer**
  - Redis
  - Cache-Aside Pattern

- **Persistence Layer**
  - PostgreSQL
  - Spring Data JPA

---

# ⚡ Runtime Flow

## URL Shortening Flow

1. User submits a long URL.
2. URL is validated.
3. Existing URL mapping is checked.
4. If found, the existing short URL is returned.
5. Otherwise:
   - A unique database ID is generated.
   - ID is encoded using Base62.
   - Mapping is stored in PostgreSQL.
   - URL is cached in Redis.
6. Generated short URL is returned.

---

## URL Redirection Flow

1. User visits the shortened URL.
2. Redis is checked first.
3. On Cache Hit:
   - Original URL is returned immediately.
4. On Cache Miss:
   - Original URL is fetched from PostgreSQL.
   - Redis cache is updated.
   - HTTP 301 Redirect is returned.

---

# ✨ Features

- 🔗 URL Shortening
- ⚡ Collision-Free Base62 Short Code Generation
- 💾 PostgreSQL Persistence
- 🚀 Redis Cache-Aside Pattern
- 🏷️ Custom Alias Support
- 🔍 URL Validation
- 🔄 Duplicate URL Detection
- ↪️ HTTP 301 Permanent Redirect
- 🎨 Modern Bootstrap UI
- 🐳 Docker Support

---

# 🛠 Technology Stack

| Layer | Technologies |
|--------|--------------|
| Frontend | HTML, Bootstrap 5, JavaScript |
| Backend | Spring Boot, Java 21 |
| Database | PostgreSQL |
| Cache | Redis |
| ORM | Spring Data JPA |
| Build Tool | Maven |
| Containerization | Docker |
| API | REST |

---

# 🏛 Design Decisions

## Counter + Base62 Encoding

Instead of generating random strings, the application uses the database-generated ID as a counter.

Each numeric ID is encoded using **Base62 (0-9, A-Z, a-z)** to generate compact, URL-safe short codes.

### Why Base62?

- Collision-Free
- URL Safe
- Fast Encoding
- Predictable
- Scalable

---

## Cache-Aside Pattern

Redis is used as a read cache.

```
Client
   │
   ▼
Redis
   │
 ┌─┴─────────────┐
 │               │
Hit            Miss
 │               │
 ▼               ▼
Return URL   PostgreSQL
                  │
                  ▼
            Update Redis
                  │
                  ▼
             Return URL
```

### Benefits

- Reduced Database Load
- Faster Redirects
- Better Scalability

---

## Duplicate URL Handling

If the same URL is shortened multiple times, the existing short URL is returned instead of creating duplicate entries.

---

## Custom Alias

Users may optionally provide their own alias.

Example:

```
http://localhost:8080/google
```

Duplicate aliases return **HTTP 409 Conflict**.

---

# 🌐 REST API

## Shorten URL

### POST `/shorten`

### Request

```json
{
    "url":"https://www.google.com"
}
```

### Response

```json
{
    "shortCode":"aB3",
    "shortUrl":"http://localhost:8080/aB3"
}
```

---

## Custom Alias

### Request

```json
{
    "url":"https://www.google.com",
    "customAlias":"google"
}
```

### Response

```json
{
    "shortCode":"google",
    "shortUrl":"http://localhost:8080/google"
}
```

---

## Redirect

### GET `/{code}`

Example

```
GET /google
```

Returns

```
301 Moved Permanently
```

Redirects to

```
https://www.google.com
```

---

# 📂 Project Structure

```
url-shortener
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.urlshortener
│   │   │       ├── cache
│   │   │       ├── config
│   │   │       ├── controller
│   │   │       ├── dto
│   │   │       ├── entity
│   │   │       ├── exception
│   │   │       ├── repository
│   │   │       ├── service
│   │   │       ├── util
│   │   │       └── UrlShortenerApplication.java
│   │   │
│   │   └── resources
│   │       ├── templates
│   │       ├── static
│   │       └── application.properties
│
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

# 🚀 Installation

Clone the repository

```bash
git clone https://github.com/<your-username>/url-shortener.git
```

Move into the project

```bash
cd url-shortener
```

Start PostgreSQL and Redis

```bash
docker compose up -d
```

Run the Spring Boot application

```bash
mvn spring-boot:run
```

Open

```
http://localhost:8080
```

---

# 🧪 API Testing

## Shorten URL

```
POST /shorten
```

### Request

```json
{
    "url":"https://spring.io"
}
```

### Response

```json
{
    "shortCode":"aB3",
    "shortUrl":"http://localhost:8080/aB3"
}
```

---

## Redirect

```
GET /aB3
```

---

# 📸 Application

## Home Screen

> Add screenshot here

---

## URL Generated

> Add screenshot here

---

## Redirect Demo

> Add screenshot here

---

# 📈 Results

- ✅ Collision-free URL generation
- ✅ Fast redirects using Redis Cache
- ✅ PostgreSQL persistence
- ✅ Cache-Aside implementation
- ✅ Custom Alias support
- ✅ URL validation
- ✅ Duplicate URL handling
- ✅ Responsive Bootstrap UI

---

# 💡 Future Enhancements

- 📊 Click Analytics
- ⏳ URL Expiration
- 🔒 JWT Authentication
- 🌍 Custom Domains
- 📈 Rate Limiting
- ☁️ AWS Deployment
- 🐳 Kubernetes Deployment
- 📊 Prometheus & Grafana
- 🔍 QR Code Generation
- 🚀 GitHub Actions CI/CD

---

# 📚 Key Learnings

This project provided hands-on experience with:

- Spring Boot
- REST API Design
- Redis Cache-Aside Pattern
- PostgreSQL
- Spring Data JPA
- Base62 Encoding
- URL Shortening System Design
- Docker
- Exception Handling
- Maven

---

# 📜 License

This project is licensed under the **MIT License**.

---

# 👨‍💻 Author

**Himral Garg**

Software Engineer | Backend Development | Distributed Systems

🔗 LinkedIn: https://www.linkedin.com/in/himral-garg-a2b30621a/

💻 GitHub: https://github.com/Himral

---

⭐ If you found this project useful, consider giving it a star!
