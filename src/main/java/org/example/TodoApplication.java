package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class TodoApplication {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("h:mm a");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoService todoService = new TodoServiceImpl();

        System.out.println("Welcome to Todo app");

        boolean exit = false;
        while (!exit) {
            System.out.println();
            System.out.println("1. Create todo");
            System.out.println("2. View todos by user id");
            System.out.println("3. Update todo");
            System.out.println("4. Update completed by user id");
            System.out.println("5. Delete todos by user id");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1 -> createTodo(scanner, todoService);
                case 2 -> viewTodos(scanner, todoService);
                case 3 -> updateTodo(scanner, todoService);
                case 4 -> updateCompletedByUserId(scanner, todoService);
                case 5 -> deleteTodos(scanner, todoService);
                case 6 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }

        scanner.close();
        System.out.println("Goodbye");
    }

    private static void createTodo(Scanner scanner, TodoService todoService) {
        System.out.print("Enter user id: ");
        int userId = readInt(scanner);

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        todoService.createTodo(userId, title, description);
        System.out.println("Todo created.");
    }

    private static void viewTodos(Scanner scanner, TodoService todoService) {
        System.out.print("Enter user id: ");
        int userId = readInt(scanner);

        List<Todo> todos = todoService.getTodoByUserId(userId);
        if (todos.isEmpty()) {
            System.out.println("No todos found.");
            return;
        }

        for (Todo todo : todos) {
            System.out.println();
            System.out.println("Id: " + todo.getId());
            System.out.println("User id: " + todo.getUserId());
            System.out.println("Title: " + todo.getTitle());
            System.out.println("Description: " + todo.getDescription());
            System.out.println("Completed: " + todo.isCompleted());
            System.out.println("Created at: " + formatTime(todo.getCreatedAt()));
            System.out.println("Updated at: " + formatTime(todo.getUpdatedAt()));
        }
    }

    private static void updateTodo(Scanner scanner, TodoService todoService) {
        System.out.print("Enter todo id: ");
        int todoId = readInt(scanner);

        System.out.print("Enter new title: ");
        String title = scanner.nextLine();

        System.out.print("Enter new description: ");
        String description = scanner.nextLine();

        System.out.print("Is completed? true/false: ");
        boolean completed = Boolean.parseBoolean(scanner.nextLine());

        todoService.updateTodo(todoId, title, description, completed);
        System.out.println("Todo updated.");
    }

    private static void updateCompletedByUserId(Scanner scanner, TodoService todoService) {
        System.out.print("Enter user id: ");
        int userId = readInt(scanner);

        System.out.print("Is completed? true/false: ");
        boolean completed = Boolean.parseBoolean(scanner.nextLine());

        todoService.updateTodoCompletedByUserId(userId, completed);
        System.out.println("Todo completion status updated for user id: " + userId);
    }

    private static void deleteTodos(Scanner scanner, TodoService todoService) {
        System.out.print("Enter user id: ");
        int userId = readInt(scanner);

        todoService.deleteTodo(userId);
        System.out.println("Todos deleted for user id: " + userId);
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static String formatTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "Not available";
        }
        return dateTime.format(TIME_FORMATTER);
    }
}
