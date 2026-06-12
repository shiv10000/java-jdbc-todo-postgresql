package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;


public class DataBase {

    public static final String DATABASE_PROPERTIES_FILE = "database.properties";
    public static final Properties DATABASE_PROPERTIES = loadDatabaseProperties();

    public static Connection getConnection() throws SQLException {
       return DriverManager.getConnection(
                DATABASE_PROPERTIES.getProperty("db.url"),
                DATABASE_PROPERTIES.getProperty("db.username"),
                DATABASE_PROPERTIES.getProperty("db.password"));
    }



    public static void initializeDatabase(){
        String sql = """
                CREATE TABLE IF NOT EXISTS todos (
                    id SERIAL PRIMARY KEY,
                    user_id INTEGER NOT NULL,
                    title VARCHAR(255) NOT NULL,
                    description TEXT,
                    completed BOOLEAN NOT NULL DEFAULT FALSE,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                )
                """;

        try( Connection connection = getConnection();
             Statement statement = connection.createStatement()){
            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static Properties loadDatabaseProperties(){
        Properties properties = new Properties();

        try(InputStream inputStream =
                        DataBase.class
                                .getClassLoader()
                                .getResourceAsStream(DATABASE_PROPERTIES_FILE))
        {
            if (inputStream ==null){
                throw new IllegalStateException(DATABASE_PROPERTIES_FILE+ " file not found.");

            }
            properties.load(inputStream);
            return properties;
        }
        catch (IOException e){
            throw new IllegalStateException("Unable to load database properties.", e);
        }
    }
}
