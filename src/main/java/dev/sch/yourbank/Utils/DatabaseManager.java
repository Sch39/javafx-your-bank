package dev.sch.yourbank.Utils;

import dev.sch.yourbank.Models.Client;

import java.sql.*;
import java.time.LocalDate;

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
    public static Client getClientData(String payeeAddress, String password) {
        Client client = null;

        String query = """
                    SELECT *
                    FROM Clients
                    WHERE PayeeAddress=? AND Password=? ;
                    """;
        try(PreparedStatement preparedStatement = getConnection().prepareStatement(query)){
            preparedStatement.setString(1, payeeAddress);
            preparedStatement.setString(2, password);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    client = new Client();
                    client.fNameProperty().set(resultSet.getString("FirstName"));
                    client.lNameProperty().set(resultSet.getString("LastName"));
                    client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));

                    LocalDate date = LocalDate.parse(resultSet.getString("Date"));
                    client.dateCreatedProperty().set(date);

                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return client;
    }

    /*
    Utils
     */
}
