# Book Management API

This project is a **practice project** built while learning **Spring Boot**.  
It demonstrates how to build a RESTful API with basic CRUD operations for managing books.

---

##  Purpose

The goal of this project is to:

- Apply Spring Boot fundamentals
- Practice building REST APIs
- Understand layered architecture (Controller → Service → Repository)
- Work with Spring Data JPA

---

##  Features

- Add a new book
- Get book by title
- Update book details
- Delete a book by ID

---

##  Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok

---

## 📂 Project Structure

```
com.book.application
│
├── Controller        # Handles HTTP requests
├── Services          # Business logic
├── Repository        # Database access
└── Entities          # Data models
```

---

## ⚙️ Configuration

```properties
spring.application.name=application
spring.h2.console.enabled=true
spring.datasource.username=root
spring.datasource.password=password
```

---

##  How to Run

1. Clone the repo:
```bash
git clone https://github.com/your-username/book-api.git
```

2. Open in your IDE (IntelliJ recommended)

3. Run the application

4. Access H2 Console:
```
http://localhost:8080/h2-console
```

---

##  API Endpoints

###  Add Book
```
POST /api/book/v1/addBook
```

### Get Book by Title
```
GET /api/book/v1/getBook/{bookName}
```

###  Update Book
```
PUT /api/book/v1/updateBook
```

###  Delete Book
```
DELETE /api/book/v1/deleteBook/{id}
```

---

##  Notes

- This project was built as part of a learning journey.
- Future improvements will include validation, DTOs, and better error handling.

---

## 👩‍💻 Author

Hasnaa Abdelrahman
