package org.example;

import java.util.List;

public interface TodoService {
    void createTodo(int userId,String title,String description);
    List<Todo> getTodoByUserId(int userId);
    void updateTodo(int todoId,String title,String description,boolean completed);
    void updateTodoCompletedByUserId(int userId, boolean completed);
    void deleteTodo(int userId);
}
