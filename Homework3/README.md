# Homework 3 — Books API (Layered Architecture, CI & Docker)

A simple Spring Boot Web API for managing books, built to demonstrate the **3-layer architecture**, **Constructor Dependency Injection via Interfaces**, **GitHub Actions CI**, and **Docker / Docker Compose**.

## Architecture

Each layer communicates **only** with the layer directly below it through an interface using constructor dependency injection:

```text
HTTP Request
   ↓
BookController           (Presentation layer — forwards requests to BookService only)
   ↓ (BookService interface)
BookServiceImpl          (Business/Logic layer — validation & rules)
   ↓ (BookRepository interface)
InMemoryBookRepository   (Data layer — in-memory List storage)
```

> `BookController` never accesses `BookRepository` directly.

### Project Structure

```text
Homework3/
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/example/books/
    │   ├── BooksApplication.java
    │   ├── controller/
    │   │   └── BookController.java
    │   ├── service/
    │   │   ├── BookService.java
    │   │   └── BookServiceImpl.java
    │   ├── repository/
    │   │   ├── BookRepository.java
    │   │   └── InMemoryBookRepository.java
    │   ├── model/
    │   │   └── Book.java
    │   └── exception/
    │       ├── BadRequestException.java
    │       ├── NotFoundException.java
    │       └── GlobalExceptionHandler.java
    └── resources/
        └── application.properties
```

The GitHub Actions workflow lives at the repository root: `.github/workflows/ci.yml`.

## Book Model

```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publishedYear": 2008
}
```

## API Endpoints

| Method | Endpoint | Description | Responses |
|---|---|---|---|
| `GET` | `/api/books` | List all books | `200 OK` (JSON array) |
| `POST` | `/api/books` | Add a new book | `201 Created` (JSON book) / `400 Bad Request` (empty `title` or `author`) |
| `DELETE` | `/api/books/{id}` | Delete a book by ID | `204 No Content` / `404 Not Found` (book does not exist) |

## How to Run

### Option 1: Docker Compose (Recommended)

From inside `Homework3/`:

```bash
cd Homework3
docker compose up --build
```

The API will be available at `http://localhost:8080/api/books`.

To stop the container:

```bash
docker compose down
```

### Option 2: Run Locally with Maven

Requires **Java 17+** and **Maven 3.9+**.

```bash
cd Homework3
mvn -B package
java -jar target/books-api.jar
```

Or run directly:

```bash
cd Homework3
mvn spring-boot:run
```

## Testing the Endpoints with `curl`

1. **List all books**
   ```bash
   curl -i http://localhost:8080/api/books
   ```

2. **Add a valid book (`201 Created`)**
   ```bash
   curl -i -X POST http://localhost:8080/api/books \
     -H "Content-Type: application/json" \
     -d '{"title":"Clean Code","author":"Robert C. Martin","isbn":"978-0132350884","publishedYear":2008}'
   ```

3. **Add a book with empty title (`400 Bad Request`)**
   ```bash
   curl -i -X POST http://localhost:8080/api/books \
     -H "Content-Type: application/json" \
     -d '{"title":"","author":"Robert C. Martin","isbn":"978-0132350884","publishedYear":2008}'
   ```

4. **Delete an existing book (`204 No Content`)**
   ```bash
   curl -i -X DELETE http://localhost:8080/api/books/1
   ```

5. **Delete a non-existent book (`404 Not Found`)**
   ```bash
   curl -i -X DELETE http://localhost:8080/api/books/999
   ```

## CI Pipeline (GitHub Actions)

On every `push`, `.github/workflows/ci.yml` sets up JDK 17 (Temurin) and executes:

```bash
mvn -B package
```

inside the `Homework3/` directory.

## Screenshots

### 1. GitHub Actions CI Pipeline Passing
![GitHub Actions CI Build](screenshots/github-actions-ci.png)

### 2. Application Running via Docker & Responding (`GET /api/books`)
![Docker API Response](screenshots/docker-api-running.png)
