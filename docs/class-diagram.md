# TodoList JDBC Class Diagram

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
        ~TodoServiceImpl()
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
        +Todo(int id, int userId, String title, String description, boolean completed, LocalDateTime createdAt, LocalDateTime updatedAt)
        +Todo(int userId, String title, String description)
        +getId() int
        +getUserId() int
        +getTitle() String
        +getDescription() String
        +isCompleted() boolean
        +getCreatedAt() LocalDateTime
        +getUpdatedAt() LocalDateTime
    }

    class DataBase {
        +String DATABASE_PROPERTIES_FILE
        +Properties DATABASE_PROPERTIES
        +getConnection() Connection
        +initializeDatabase() void
        +loadDatabaseProperties() Properties
    }

    class Connection {
        <<JDBC>>
    }

    class PreparedStatement {
        <<JDBC>>
    }

    class ResultSet {
        <<JDBC>>
    }

    TodoApplication ..> TodoService : uses
    TodoApplication ..> Todo : displays
    TodoServiceImpl ..|> TodoService : implements
    TodoServiceImpl ..> DataBase : gets connections
    TodoServiceImpl ..> Todo : creates from rows
    DataBase ..> Connection : returns
    TodoServiceImpl ..> PreparedStatement : executes SQL
    TodoServiceImpl ..> ResultSet : maps data
```

## Design Summary

- `TodoApplication` is the console UI. It reads user input, calls service methods, and prints todo data.
- `TodoService` is the service contract. It defines the todo operations without exposing JDBC details.
- `TodoServiceImpl` contains the JDBC CRUD logic. It talks to PostgreSQL using `Connection`, `PreparedStatement`, and `ResultSet`.
- `Todo` is the model/entity class. It represents one row from the `todos` table.
- `DataBase` centralizes database setup and connection creation. It loads credentials from `database.properties` and creates the `todos` table if needed.

## Current Flow

```mermaid
flowchart LR
    A["TodoApplication<br/>Console menu"] --> B["TodoService<br/>Interface"]
    B --> C["TodoServiceImpl<br/>JDBC implementation"]
    C --> D["DataBase<br/>Connection + table setup"]
    D --> E[("PostgreSQL<br/>todos table")]
    C --> F["Todo<br/>Model object"]
    A --> F
```
