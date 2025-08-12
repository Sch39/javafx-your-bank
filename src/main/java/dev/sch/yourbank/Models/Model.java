package dev.sch.yourbank.Models;

import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Views.AccountType;
import dev.sch.yourbank.Views.ViewFactory;

public class Model {
    private final ViewFactory viewFactory;
    private static Model instance;
    private AccountType accountType = AccountType.CLIENT;

//    Admin property

//    Client property
    private Client client;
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

    public void loginClient(String username, String password) {
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;
        client = DatabaseManager.getClientData(username, password);
        if (client != null) {
            isClientLoggedIn = true;
        }
    }

    /*
    admin method
     */
}