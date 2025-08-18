package dev.sch.yourbank.Utils;

import dev.sch.yourbank.Models.*;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
    public static Admin getAdmin(String username) {
        Admin admin = null;
        String query = "SELECT * FROM Admins WHERE Username = ?";

        try(PreparedStatement preparedStatement = getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, username);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    admin = new Admin();
                    admin.idProperty().set(resultSet.getLong("ID"));
                    admin.fNameProperty().set(resultSet.getString("FirstName"));
                    admin.lNameProperty().set(resultSet.getString("LastName"));
                    admin.usernameProperty().set(resultSet.getString("Username"));
                    admin.passwordProperty().set(resultSet.getString("Password"));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return admin;
    }

    public static List<Client> searchClientsByPayeeAddress(String payeeAddress) {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT * FROM Clients WHERE PayeeAddress = ?";
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setString(1, payeeAddress);
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    Client client = new Client();
                    client.idProperty().set(resultSet.getInt("ID"));
                    client.fNameProperty().set(resultSet.getString("FirstName"));
                    client.lNameProperty().set(resultSet.getString("LastName"));
                    client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));
                    client.dateCreatedProperty().set(LocalDate.parse(resultSet.getString("Date")));
                    clients.add(client);
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return clients;
    }

    public static int updateSavingBalance(String payeeAddress, BigDecimal amount) {
        int affectedRows = 0;
        String query = "UPDATE SavingsAccounts SET Balance = Balance + ? WHERE Owner = ?";
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setBigDecimal(1, amount);
            ps.setString(2, payeeAddress);
            affectedRows = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return affectedRows;
    }
    public static int updateCheckingBalance(String payeeAddress, BigDecimal amount) {
        int affectedRows = 0;
        String query = "UPDATE CheckingAccounts SET Balance = Balance + ? WHERE Owner = ?";
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setBigDecimal(1, amount);
            ps.setString(2, payeeAddress);
            affectedRows = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return affectedRows;
    }
    /*
    Client
     */
    public static Client getClient(String payeeAddress) {
        Client client = null;

        String query = """
                    SELECT *
                    FROM Clients
                    WHERE PayeeAddress=?;
                    """;
        try(PreparedStatement preparedStatement = getConnection().prepareStatement(query)){
            preparedStatement.setString(1, payeeAddress);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    client = new Client();
                    client.idProperty().set(resultSet.getInt("ID"));
                    client.fNameProperty().set(resultSet.getString("FirstName"));
                    client.lNameProperty().set(resultSet.getString("LastName"));
                    client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));
                    client.passwordProperty().set(resultSet.getString("Password"));

                    LocalDate date = LocalDate.parse(resultSet.getString("Date"));
                    client.dateCreatedProperty().set(date);

                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return client;
    }

    public static void createClient(Connection conn, String firstName, String lastName, String password, String payeeAddress, LocalDate date) throws SQLException {
        String query = """
                    INSERT INTO Clients(FirstName, LastName, Password, PayeeAddress, Date)
                    VALUES (?, ?, ?, ?, ?);
        """;
        try(PreparedStatement preparedStatement = conn.prepareStatement(query)){
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, password);
            preparedStatement.setString(4, payeeAddress);
            preparedStatement.setString(5, date.toString());

            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("created client");
            }
        }
    }

    public static void createCheckingAccount(Connection conn, String owner, String accountNumber, double tLimit, double balance) throws SQLException {
        String query = """
                    INSERT INTO CheckingAccounts(Owner,AccountNumber,TransactionLimit, Balance)
                    VALUES(?, ?, ?, ?);
        """;
        try(PreparedStatement preparedStatement = conn.prepareStatement(query)){
            preparedStatement.setString(1, owner);
            preparedStatement.setString(2, accountNumber);
            preparedStatement.setDouble(3, tLimit);
            preparedStatement.setDouble(4, balance);

            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("created checking account");
            }
        }
    }
    public static void createSavingAccount(Connection conn, String owner, String accountNumber, double wLimit, double balance) throws SQLException {
        String query = """
                    INSERT INTO SavingsAccounts(Owner,AccountNumber,WithdrawalLimit, Balance)
                    VALUES(?, ?, ?, ?);
        """;
        try(PreparedStatement preparedStatement = conn.prepareStatement(query)){
            preparedStatement.setString(1, owner);
            preparedStatement.setString(2, accountNumber);
            preparedStatement.setDouble(3, wLimit);
            preparedStatement.setDouble(4, balance);

            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("created saving account");
            }
        }
    }

    public static List<Client> getClients() {
        List<Client> clients = new ArrayList<>();
        String query = """
                    SELECT * from Clients;
        """;
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    Client client = new Client();
                    client.idProperty().set(resultSet.getInt("ID"));
                    client.fNameProperty().set(resultSet.getString("FirstName"));
                    client.lNameProperty().set(resultSet.getString("LastName"));
                    client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));
                    client.passwordProperty().set(resultSet.getString("Password"));
                    client.dateCreatedProperty().set(LocalDate.parse(resultSet.getString("Date")));

                    clients.add(client);
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return clients;
    }

    public static List<Transaction> getTransactions(String payeeAddress, int limit) {
        List<Transaction> transactions = new ArrayList<>();
        String query = """
                SELECT * FROM Transactions
                WHERE Sender = ? OR Receiver = ?
                ORDER BY Date DESC
                LIMIT ?;
                """;
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setString(1, payeeAddress);
            ps.setString(2, payeeAddress);
            ps.setInt(3, limit);
            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    Transaction transaction = new Transaction(
                            resultSet.getString("Sender"),
                            resultSet.getString("Receiver"),
                            resultSet.getBigDecimal("Amount"),
                            LocalDateTime.parse(resultSet.getString("Date")),
                            resultSet.getString("Message")
                    );
                    transactions.add(transaction);
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  transactions;
    }

    public static Model.TransferStatus transferSavingsAccount(
            String senderPayee,
            String receiverPayee,
            BigDecimal amount,
            String message
    ){
        Connection conn = getConnection();
        try{
            conn.setAutoCommit(false);

            Client receiverClient = getClient(receiverPayee);
            if(receiverClient == null){
                return Model.TransferStatus.RECEIVER_NOT_FOUND;
            }
//            get sender balance
            BigDecimal senderBalance = BigDecimal.ZERO;
            String selectQuery = """
                    SELECT Balance
                    FROM SavingsAccounts
                    WHERE Owner = ?
            """;
            try(PreparedStatement ps = conn.prepareStatement(selectQuery)){
                ps.setString(1, senderPayee);
                try (ResultSet resultSet = ps.executeQuery()) {
                    if (resultSet.next()) {
                        senderBalance = resultSet.getBigDecimal("Balance");
                    }else {
                        throw new SQLException("Sender account not found!");
                    }
                }
            }
//            check sender balance enough for transfer
            if (senderBalance.compareTo(amount) < 0) {
                return Model.TransferStatus.INSUFFICIENT_FUNDS;
            }

//          reduce sender balance
        String updateSenderQuery = """
                UPDATE SavingsAccounts
                SET Balance = Balance - ?
                WHERE Owner = ?
        """;
            try(PreparedStatement ps = conn.prepareStatement(updateSenderQuery)){
                ps.setBigDecimal(1, amount);
                ps.setString(2, senderPayee);
                ps.executeUpdate();
            }

//            add balance to receiver
            String updateReceiverQuery = """
                UPDATE SavingsAccounts
                SET Balance = Balance + ?
                WHERE Owner = ?
            """;
            try(PreparedStatement ps = conn.prepareStatement(updateReceiverQuery)){
                ps.setBigDecimal(1, amount);
                ps.setString(2, receiverPayee);
                ps.executeUpdate();
            }

//            add transactions history
            String createTransactionsQuery = """
                INSERT INTO Transactions(Sender, Receiver, Amount, Date, Message)
                VALUES(?, ?, ?, ?, ?);
            """;
            try(PreparedStatement ps = conn.prepareStatement(createTransactionsQuery)){
                ps.setString(1, senderPayee);
                ps.setString(2, receiverPayee);
                ps.setBigDecimal(3, amount);
                ps.setString(4, LocalDateTime.now().toString());
                ps.setString(5, message);
                ps.executeUpdate();
            }

            conn.commit();
            return Model.TransferStatus.TRANSFER_SUCCESS;
        }catch (SQLException e){
            e.printStackTrace();
            try {
                conn.rollback();
            }catch (SQLException ex) {
                ex.printStackTrace();
            }
            return Model.TransferStatus.TRANSFER_FAILED;
        }finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    /*
    Utils
     */
    public static int countDuplicatePayeeAddressWIthPrefix(String prefix) {
        String query = """
                    SELECT COUNT(*) FROM Clients
                    WHERE PayeeAddress LIKE ?
        """;
        int count = 0;
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setString(1, prefix+"%");
            try(ResultSet rs = ps.executeQuery()){
                count = rs.getInt(1);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return count;
    }
    public static void closeConnection() {
        Connection conn = getConnection();
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static CheckingAccount getCheckingAccountByOwner(String owner) {
        String query = """
                    SELECT * from CheckingAccounts WHERE Owner = ?;
        """;
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setString(1, owner);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    return new CheckingAccount(
                            rs.getInt("ID"),
                            rs.getString("Owner"),
                            rs.getString("AccountNumber"),
                            rs.getBigDecimal("Balance"),
                            rs.getInt("TransactionLimit")
                    );
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public static SavingAccount getSavingAccountByOwner(String owner) {
        String query = """
                    SELECT * from SavingsAccounts WHERE Owner = ?;
        """;
        try(PreparedStatement ps = getConnection().prepareStatement(query)){
            ps.setString(1, owner);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    return new SavingAccount(
                            rs.getInt("ID"),
                            rs.getString("Owner"),
                            rs.getString("AccountNumber"),
                            rs.getBigDecimal("Balance"),
                            rs.getInt("WithdrawalLimit")
                    );
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
