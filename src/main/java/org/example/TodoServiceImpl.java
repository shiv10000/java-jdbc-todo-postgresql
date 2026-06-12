package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TodoServiceImpl implements TodoService{

    TodoServiceImpl(){
        DataBase.initializeDatabase();
    }



    @Override
    public void createTodo(int userId, String title, String description) {
        String sql = "INSERT INTO todos (user_id,title,description) VALUES (?,?,?)";
        try ( Connection con = DataBase.getConnection();
              PreparedStatement preparedStatement = con.prepareStatement(sql);
        ){
            preparedStatement.setInt(1,userId);
            preparedStatement.setString(2,title);
            preparedStatement.setString(3,description);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Todo> getTodoByUserId(int userId) {
        String sql = "SELECT * FROM todos WHERE user_id = ?";
        try (Connection con = DataBase.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql);
        ) {
            preparedStatement.setInt(1, userId);
           ResultSet resultSet = preparedStatement.executeQuery();
            List<Todo> todos = new ArrayList<>();

            while (resultSet.next()){
                Todo todo = new Todo(
                        resultSet.getInt("id"),
                        resultSet.getInt("user_id"),
                        resultSet.getString("title"),
                        resultSet.getString("description"),
                        resultSet.getBoolean("completed"),
                        resultSet.getTimestamp("created_at").toLocalDateTime(),
                        resultSet.getTimestamp("updated_at").toLocalDateTime()
                );
                todos.add(todo);
            }
            return todos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

        @Override
         public void updateTodo(int todoId, String title, String description, boolean completed) {

            String sql = """
                    UPDATE todos
                    SET title = ?,
                        description = ?,
                        completed = ?,
                        updated_at = CURRENT_TIMESTAMP
                    WHERE id = ?
                    """;

            try( Connection con = DataBase.getConnection();
                 PreparedStatement preparedStatement = con.prepareStatement(sql);
            ) {

                preparedStatement.setString(1,title);
                preparedStatement.setString(2,description);
                preparedStatement.setBoolean(3,completed);
                preparedStatement.setInt(4,todoId);
                preparedStatement.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }

    @Override
    public void updateTodoCompletedByUserId(int userId, boolean completed) {
        String sql = """
                UPDATE todos
                SET completed = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE user_id = ?
                """;

        try (Connection con = DataBase.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql);
        ) {
            preparedStatement.setBoolean(1, completed);
            preparedStatement.setInt(2, userId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteTodo(int userId) {
        String sql = "DELETE FROM todos WHERE user_id = ?";
        try(Connection con = DataBase.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql);
        ) {
            preparedStatement.setInt(1,userId);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
