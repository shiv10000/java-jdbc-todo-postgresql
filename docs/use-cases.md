# TodoList JDBC Use Cases

## Actor

### Todo User

The Todo User interacts with the console menu to manage todo records stored in PostgreSQL.

## Use Case Summary

| Use Case | Description |
| --- | --- |
| Create todo | Add a new todo with user id, title, and description. |
| View todos by user id | Fetch and display all todos belonging to a selected user id. |
| Update todo | Update the title, description, and completed status of a todo by todo id. |
| Update completion by user id | Set all todos for a user id as completed or incomplete. |
| Delete todos by user id | Delete all todos belonging to a selected user id. |
| Exit application | Close the console application. |

## Use Case Details

### Create Todo

- The user selects `Create todo`.
- The application asks for user id, title, and description.
- The service inserts a new row into the `todos` table.
- The todo is created with `completed` set to `false`.

### View Todos By User Id

- The user selects `View todos by user id`.
- The application asks for a user id.
- The service queries the `todos` table by `user_id`.
- The application prints each todo with id, title, description, completed status, created time, and updated time.

### Update Todo

- The user selects `Update todo`.
- The application asks for todo id, new title, new description, and completed status.
- The service updates the matching todo row.
- The `updated_at` column is refreshed with the current timestamp.

### Update Completion By User Id

- The user selects `Update completed by user id`.
- The application asks for user id and completed status.
- The service updates all todos matching the selected `user_id`.
- The `updated_at` column is refreshed for changed rows.

### Delete Todos By User Id

- The user selects `Delete todos by user id`.
- The application asks for a user id.
- The service deletes all todos matching the selected `user_id`.

### Exit Application

- The user selects `Exit`.
- The scanner closes and the application ends.

## Application Flow

```mermaid
flowchart TD
    A["Start application"] --> B["Initialize TodoServiceImpl"]
    B --> C["Create todos table if needed"]
    C --> D["Show console menu"]
    D --> E{"Choose option"}
    E -->|Create| F["Insert todo"]
    E -->|View| G["Select todos by user id"]
    E -->|Update| H["Update todo by id"]
    E -->|Update completed| I["Update todos by user id"]
    E -->|Delete| J["Delete todos by user id"]
    E -->|Exit| K["Close application"]
    F --> D
    G --> D
    H --> D
    I --> D
    J --> D
```
