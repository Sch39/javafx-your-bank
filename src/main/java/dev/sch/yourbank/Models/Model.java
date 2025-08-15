package dev.sch.yourbank.Models;

import dev.sch.yourbank.Utils.BCryptUtil;
import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Views.AccountType;
import dev.sch.yourbank.Views.ViewFactory;

public class Model {
    private final ViewFactory viewFactory;
    private static Model instance;
    private AccountType accountType = AccountType.CLIENT;

//    Admin property
    private Admin admin;
    private boolean isAdminLoggedIn = false;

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

    public Client getClient() {
        return client;
    }

    public void loginClient(String username, String password) {
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;
        client = DatabaseManager.getClient(username);
        if (client != null
        && BCryptUtil.checkPassword(password, client.passwordProperty().get())) {
            isClientLoggedIn = true;
        }
    }

    public void clearClientLoginSession() {
        client = null;
        isClientLoggedIn = false;
    }
    /*
    admin method
     */
    public boolean isAdminLoggedIn() {
        return isAdminLoggedIn;
    }

    public void setAdminLoggedIn(boolean adminLoggedIn) {
        isAdminLoggedIn = adminLoggedIn;
    }

    public void loginAdmin(String username, String password) {
        admin = DatabaseManager.getAdmin(username);
        if (admin != null
        && BCryptUtil.checkPassword(password, admin.passwordProperty().get())) {
            isAdminLoggedIn = true;
        }
    }
    public void clearAdminLoginSession() {
        admin = null;
        isAdminLoggedIn = false;
    }
    /*
    Utilities
     */
}