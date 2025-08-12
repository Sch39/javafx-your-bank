package dev.sch.yourbank.Utils;

import dev.sch.yourbank.Models.Admin;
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
    public static Admin getAdmin(String usename, String password) {
        Admin admin = null;
        String query = "SELECT * FROM Admins WHERE Username = ? AND Password = ?";

        try(PreparedStatement preparedStatement = getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, usename);
            preparedStatement.setString(2, password);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    admin = new Admin();
                    System.out.println("id: " + resultSet.getInt("ID"));
                    admin.idProperty().set(resultSet.getLong("ID"));
                    admin.fNameProperty().set(resultSet.getString("FirstName"));
                    admin.lNameProperty().set(resultSet.getString("LastName"));
                    admin.usernameProperty().set(resultSet.getString("Username"));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return admin;
    }

    /*
    Client
     */
    public static Client getClient(String payeeAddress, String password) {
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
