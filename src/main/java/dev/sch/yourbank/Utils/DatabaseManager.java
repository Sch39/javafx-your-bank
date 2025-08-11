package dev.sch.yourbank.Utils;

import java.sql.*;

public class DatabaseManager {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                String dbPath = "D:\\Development_env\\Belajar\\Udemy\\JavaFX Master Class Create A Banking Application\\your-bank\\src\\main\\java\\dev\\sch\\yourbank\\Data\\yourbank.db";
                connection = DriverManager.getConnection("jdbc:sqlite:"+dbPath);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return connection;
    }

    /*
    Admin
     */

    /*
    Client
     */
    public static ResultSet getClientData(String payeeAddress, String password) {
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try{
            String query = """
                    SELECT *
                    FROM Clients
                    WHERE PayeeAddress=? AND Password=? ;
                    """;
            preparedStatement = getConnection().prepareStatement(query);
            preparedStatement.setString(1, payeeAddress);
            preparedStatement.setString(2, password);

            resultSet = preparedStatement.executeQuery();
        System.out.println("resultSet: "+resultSet.getFetchSize());
        }catch (SQLException e){
            e.printStackTrace();
        }

        return resultSet;
    }

    /*
    Utils
     */
}
