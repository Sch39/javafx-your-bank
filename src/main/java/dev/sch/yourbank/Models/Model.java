package dev.sch.yourbank.Models;

import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Views.AccountType;
import dev.sch.yourbank.Views.ViewFactory;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Model {
    private final ViewFactory viewFactory;
    private static Model instance;
    private AccountType accountType = AccountType.CLIENT;

//    Admin property

//    Client property
    private final Client client;
    private boolean isClientLoggedIn = false;

    public Model() {
        this.viewFactory = new  ViewFactory();

        this.client = new Client();
    }

    public static synchronized Model getInstance() {
        if (instance == null) {
            instance = new Model();
        }

        return instance;
    }

    public ViewFactory getViewFactory() {
        return viewFactory;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    /*
       client method
     */
    public boolean isClientLoggedIn() {
        return isClientLoggedIn;
    }
    public void setClientLoggedIn(boolean isClientLoggedIn) {
        this.isClientLoggedIn = isClientLoggedIn;
    }

    public Client getClient() {
        return client;
    }

    public void loginCLient(String username, String password) {
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;
        ResultSet resultSet = DatabaseManager.getClientData(username, password);
        try {
            if (resultSet != null && resultSet.isBeforeFirst()){
                client.fNameProperty().set(resultSet.getString("FirstName"));
                client.lNameProperty().set(resultSet.getString("LastName"));
                client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));

                LocalDate date = LocalDate.parse(resultSet.getString("Date"));
                client.dateCreatedProperty().set(date);
                isClientLoggedIn = true;
                System.out.println("successfully logged in");
            }else {
                System.out.println("resultSet.isBeforeFirst(): false");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*
    admin method
     */
}