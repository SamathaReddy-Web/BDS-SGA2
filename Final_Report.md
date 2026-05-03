# Spring Boot Library Management System - Assignment Report

## 1. Introduction
This document explains the step-by-step approach taken to build a Spring Boot application managing two entities: **Author** and **Book**. The application performs Create, Read, and Update (CRU) operations, uses Spring Data JPA for data access, incorporates a custom inner join query, and presents the user interface using JSP.

## 2. Entity Relationship Design
We selected **Author** and **Book** as the two entities to demonstrate a One-to-Many relationship.
*   **Author Entity:** Represents an author of books. It contains an `id`, `name`, and `email`. It has a One-to-Many relationship with the `Book` entity (`@OneToMany(mappedBy = "author")`).
*   **Book Entity:** Represents a book written by an author. It contains an `id`, `title`, `isbn`, and an `author_id` which acts as a foreign key (`@ManyToOne`, `@JoinColumn`).

## 3. Implementation Details

### 3.1 Database and Population
The application uses an embedded **H2 Database** to simplify testing and evaluation. The tables are automatically created by Hibernate/JPA due to the `spring.jpa.hibernate.ddl-auto=update` property.
A `data.sql` file was placed in `src/main/resources` containing `INSERT` statements to pre-populate 10 Authors and 10 Books into the database automatically upon application startup.

### 3.2 Read Operation
*   **JSP View:** `list-books.jsp` lists all books using JSTL `<c:forEach>`.
*   **Controller:** `LibraryController.java` maps the `/books` endpoint and fetches the list of books to bind to the view model.
*   **Custom Query:** In `BookRepository.java`, we implemented a custom query performing an inner join:
    ```java
    @Query("SELECT b FROM Book b JOIN FETCH b.author")
    List<Book> findAllBooksWithAuthor();
    ```

*Screenshot placeholder: [Insert screenshot showing the list of books on http://localhost:8080/books]*

### 3.3 Create Operation
*   **JSP View:** `add-book.jsp` contains an HTML form. The author dropdown is dynamically populated from the database.
*   **Controller:** 
    *   `GET /books/add` displays the form.
    *   `POST /books/add` handles form submission. It receives the `Book` object and saves it via `LibraryService`.
*   **Exception Handling:** A `@ControllerAdvice` class `GlobalExceptionHandler.java` catches `DataIntegrityViolationException` (e.g., if a duplicate ISBN is entered) and displays a user-friendly message on `error-page.jsp`.

*Screenshot placeholder: [Insert screenshot showing the Add Book form]*

### 3.4 Update Operation
*   **JSP View:** `edit-book.jsp` contains a form pre-filled with the existing book's details.
*   **Controller:** 
    *   `GET /books/edit/{id}` retrieves the specific book and populates the form.
    *   `POST /books/edit/{id}` receives the updated data, sets the ID to ensure it updates the existing record, and saves it.

*Screenshot placeholder: [Insert screenshot showing the Edit Book form]*

### 3.5 Testing
Unit tests were implemented using JUnit and Mockito.
*   `LibraryServiceTest.java`: Uses Mockito `@Mock` for repositories and `@InjectMocks` for the service to test business logic isolation.
*   `BookRepositoryTest.java`: Uses `@DataJpaTest` to verify that the custom inner join query executes successfully against an embedded test database.

## 4. Challenges Faced and Solutions
*   **Challenge:** Implementing JSP views in modern Spring Boot (which prefers Thymeleaf) required adding specific dependencies (`tomcat-embed-jasper` and `jakarta.servlet.jsp.jstl-api`) and manually configuring the application properties for prefixes and suffixes (`spring.mvc.view.prefix=/WEB-INF/jsp/`).
*   **Solution:** Correct dependencies were included in the `pom.xml`, and `Application.java` was modified to extend `SpringBootServletInitializer` to properly support JSP rendering within an embedded Tomcat container.
*   **Challenge:** N+1 Query Problem when retrieving books and their authors.
*   **Solution:** Addressed this using the `JOIN FETCH` directive in the custom `@Query` within `BookRepository.java`, ensuring both book and author data are fetched in a single optimized SQL query.

## 5. Github URL
*[Replace with your Github Repository URL here after pushing the code]*
