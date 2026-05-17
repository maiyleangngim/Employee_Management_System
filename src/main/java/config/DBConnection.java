package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:6767/employee_db",
                    "",
                    ""
            );
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
