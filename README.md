# TodoList JDBC

![Java](https://img.shields.io/badge/Java-25-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-336791)
![JDBC](https://img.shields.io/badge/Persistence-JDBC-brightgreen)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

TodoList JDBC is a beginner-friendly console-based Java project for students and developers who want to explore how JDBC works with PostgreSQL. It keeps the application small and practical, so you can clearly see how Java connects to a database, sends SQL queries, reads results, and performs basic CRUD operations.

The project follows a simple layered design where the console interface stays separate from the service contract, the JDBC implementation, and the todo model. It also includes a class diagram, database schema, setup instructions, screenshots, and contribution notes so beginners can understand the complete flow step by step.

## Table of Contents

- [Features](#features)
- [Who This Project Is For](#who-this-project-is-for)
- [What You Will Learn](#what-you-will-learn)
- [Application Screenshots](#application-screenshots)
- [Project Structure](#project-structure)
- [Class Diagram](#class-diagram)
- [Database Schema](#database-schema)
- [Actor](#actor)
- [Use Cases](#use-cases)
- [How to Run](#how-to-run)
- [Configuration](#configuration)
- [Design Notes](#design-notes)
- [Contributing](#contributing)
- [License](#license)

## Features

- Create a todo for a user.
- View todos by user id.
- Update todo title, description, and completion status.
- Mark all todos completed or incomplete for a user id.
- Delete todos by user id.
- Automatically create the `todos` table if it does not already exist.
- Load database credentials from a local ignored `database.properties` file.

## Who This Project Is For

This project is made for beginners who want to:

- Learn how JDBC connects Java applications with a relational database.
- Practice CRUD operations using real SQL queries.
- Understand how `Connection`, `PreparedStatement`, and `ResultSet` work.
- See how a simple Java console application can be connected to PostgreSQL.
- Explore a clean project structure before moving to bigger frameworks like Spring Boot.

## What You Will Learn

By reading and running this project, you will understand:

- How to load database credentials from a `.properties` file.
- How to create a PostgreSQL table from Java code.
- How to insert, select, update, and delete records using JDBC.
- How to map database rows into Java objects.
- How to separate application logic using an interface and implementation class.

## Application Screenshots

### Main Menu

![Main menu](images/main-menu.png)

### Create Todo

![Create todo](images/create-todo.png)

### View Todos

![View todos](images/view-todos.png)

### Update Todo

![Update todo](images/update-todo.png)

### Delete Todo

![Delete todo](images/delete-todo.png)

## Project Structure

```text
TodoList_Jdbc/
|-- .github/
|   `-- ISSUE_TEMPLATE/
|-- docs/
|   |-- class-diagram.md
|   `-- use-cases.md
|-- images/
|   |-- create-todo.png
|   |-- delete-todo.png
|   |-- main-menu.png
|   |-- update-todo.png
|   `-- view-todos.png
|-- src/
|   `-- main/
|       |-- java/
|       |   `-- org/example/
|       |       |-- DataBase.java
|       |       |-- Todo.java
|       |       |-- TodoApplication.java
|       |       |-- TodoService.java
|       |       `-- TodoServiceImpl.java
|       `-- resources/
|           `-- database.properties.example
|-- DATABASE_SCHEMA.sql
|-- CONTRIBUTING.md
|-- LICENSE
|-- pom.xml
`-- README.md
```

## Class Diagram

The full class diagram is available in [docs/class-diagram.md](docs/class-diagram.md).

```mermaid
classDiagram
    class TodoApplication {
        -DateTimeFormatter TIME_FORMATTER
        +main(String[] args) void
        -createTodo(Scanner scanner, TodoService todoService) void
        -viewTodos(Scanner scanner, TodoService todoService) void
        -updateTodo(Scanner scanner, TodoService todoService) void
        -updateCompletedByUserId(Scanner scanner, TodoService todoService) void
        -deleteTodos(Scanner scanner, TodoService todoService) void
        -readInt(Scanner scanner) int
        -formatTime(LocalDateTime dateTime) String
    }

    class TodoService {
        <<interface>>
        +createTodo(int userId, String title, String description) void
        +getTodoByUserId(int userId) List~Todo~
        +updateTodo(int todoId, String title, String description, boolean completed) void
        +updateTodoCompletedByUserId(int userId, boolean completed) void
        +deleteTodo(int userId) void
    }

    class TodoServiceImpl {
        +createTodo(int userId, String title, String description) void
        +getTodoByUserId(int userId) List~Todo~
        +updateTodo(int todoId, String title, String description, boolean completed) void
        +updateTodoCompletedByUserId(int userId, boolean completed) void
        +deleteTodo(int userId) void
    }

    class Todo {
        -int id
        -int userId
        -String title
        -String description
        -boolean completed
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
    }

    class DataBase {
        +String DATABASE_PROPERTIES_FILE
        +Properties DATABASE_PROPERTIES
        +getConnection() Connection
        +initializeDatabase() void
        +loadDatabaseProperties() Properties
    }

    TodoApplication ..> TodoService : uses
    TodoApplication ..> Todo : displays
    TodoServiceImpl ..|> TodoService : implements
    TodoServiceImpl ..> DataBase : uses
    TodoServiceImpl ..> Todo : maps rows
```

## Database Schema

The database schema is available in [DATABASE_SCHEMA.sql](DATABASE_SCHEMA.sql).

```sql
CREATE TABLE IF NOT EXISTS todos (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    completed BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
```

## Actor

The current application has one actor:

- `Todo User`: uses the console menu to create, view, update, complete, and delete todo records.

## Use Cases

The use cases are documented in [docs/use-cases.md](docs/use-cases.md).

### Todo User

- Create a todo.
- View all todos for a user id.
- Update a selected todo.
- Change completion status for all todos belonging to a user id.
- Delete todos belonging to a user id.
- Exit the application.

## How to Run

1. Install these tools:

   - Java Development Kit compatible with the version configured in [pom.xml](pom.xml).
   - Apache Maven.
   - PostgreSQL.

2. Create a PostgreSQL database.

   Example:

   ```sql
   CREATE DATABASE todo_db;
   ```

3. Create your local database configuration file.

   ```bash
   cp src/main/resources/database.properties.example src/main/resources/database.properties
   ```

4. Update `src/main/resources/database.properties` with your PostgreSQL details.

   ```properties
   db.url=jdbc:postgresql://localhost:5432/todo_db
   db.username=your_username
   db.password=your_password
   ```

5. Build the project.

   ```bash
   mvn clean package
   ```

6. Run the application.

   ```bash
   mvn exec:java
   ```

## Configuration

The real `database.properties` file is intentionally ignored by Git because it contains local database credentials.

Commit this file:

```text
src/main/resources/database.properties.example
```

Do not commit this file:

```text
src/main/resources/database.properties
```

## Design Notes

- `TodoApplication` is responsible for console input and output.
- `TodoService` defines the operations supported by the application.
- `TodoServiceImpl` contains all JDBC CRUD queries.
- `DataBase` loads configuration, creates connections, and initializes the table.
- `Todo` is the data model used by the application.

## Contributing

Contributions are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening an issue or pull request.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
