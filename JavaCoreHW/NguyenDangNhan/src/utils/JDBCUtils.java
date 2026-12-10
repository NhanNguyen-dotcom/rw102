package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCUtils {
    private static Connection connection;
    public static Connection getConnection(){
        String url = "jdbc:mysql://localhost:3306/Student_Management";
        String username = "root";
        String password = "root";
        try{
            connection = DriverManager.getConnection(url, username, password);
        }catch (Exception e){
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection(Connection connection){
        try {
            if(connection != null){
                connection.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
