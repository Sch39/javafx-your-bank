package dev.sch.yourbank.Models;

import dev.sch.yourbank.Utils.BCryptUtil;
import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Views.AccountType;
import dev.sch.yourbank.Views.ViewFactory;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.List;

public class Model {
    private final ViewFactory viewFactory;
    private static Model instance;
    private AccountType accountType = AccountType.CLIENT;

    private final ObservableList<Client> clientsObs = FXCollections.observableArrayList();
    private final ObservableList<Client> clientsSearchedObs = FXCollections.observableArrayList();
    private final ObservableList<Transaction> latestTransactions = FXCollections.observableArrayList();
    private final ObservableList<Transaction> allTransactions = FXCollections.observableArrayList();

//    Admin property
    private Admin admin;
    private boolean isAdminLoggedIn = false;

//    Client property
    private ObjectProperty<Client> client;
    private boolean isClientLoggedIn = false;

    public Model() {
        this.viewFactory = new  ViewFactory();
        this.client = new SimpleObjectProperty<>();

        client.addListener((obs, oldClient, newClient) -> {
            if (newClient != null) {
                updateLatestTransactions(newClient.payeeAddressProperty().get());
                updateAllTransactions(newClient.payeeAddressProperty().get());
            }
        });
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
        return client.get();
    }

    public ObjectProperty<Client> clientProperty() {
        return client;
    }

    public void refreshClientData() {
        Client oldClient = getClient();
        if (oldClient != null) {
            client.set(DatabaseManager.getClient(oldClient.payeeAddressProperty().get()));
            if (client.get() != null) {
                client.get().savingAccountProperty().set(DatabaseManager.getSavingAccountByOwner(client.get().payeeAddressProperty().get()));
                client.get().checkingAccountProperty().set(DatabaseManager.getCheckingAccountByOwner(client.get().payeeAddressProperty().get()));
            }
        }
    }

    public void loginClient(String username, String password) {
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;
        client.set(DatabaseManager.getClient(username));
        if (client.get() != null
        && BCryptUtil.checkPassword(password, client.get().passwordProperty().get())) {
            client.get().savingAccountProperty().set(DatabaseManager.getSavingAccountByOwner(client.get().payeeAddressProperty().get()));
            client.get().checkingAccountProperty().set(DatabaseManager.getCheckingAccountByOwner(client.get().payeeAddressProperty().get()));
            isClientLoggedIn = true;
        }
    }

    public void clearClientLoginSession() {
        client.set(null);
        isClientLoggedIn = false;
    }

    public ObservableList<Transaction> getLatestTransactions() {
        return latestTransactions;
    }
    private void updateLatestTransactions(String payeeAddress) {
        latestTransactions.clear();
        latestTransactions.addAll(
                DatabaseManager.getTransactions(payeeAddress, 5)
        );
    }
    private void updateAllTransactions(String payeeAddress) {
        allTransactions.clear();
        allTransactions.addAll(
                DatabaseManager.getTransactions(payeeAddress, -1)
        );
    }
    public ObservableList<Transaction> getAllTransactions() {
        return allTransactions;
    }

    public TransferStatus transferMoney(String from, String to, BigDecimal amount, String message) {
        return DatabaseManager.transferSavingsAccount(from, to, amount, message);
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

    public ObservableList<Client> getClientsSearchedObs(String payeeAddress) {
        clientsSearchedObs.clear();
        List<Client> clients = DatabaseManager.searchClientsByPayeeAddress(payeeAddress);
        for (Client client : clients) {
            client.savingAccountProperty().set(DatabaseManager.getSavingAccountByOwner(client.payeeAddressProperty().get()));
            client.checkingAccountProperty().set(DatabaseManager.getCheckingAccountByOwner(client.payeeAddressProperty().get()));

            clientsSearchedObs.add(client);
        }
        return clientsSearchedObs;
    }

    /*
    Utilities
     */

    public ObservableList<Client> getClients() {
        return clientsObs;
    }
    public void refreshClients() {
        clientsObs.clear();
        List<Client> clients = DatabaseManager.getClients();
        for (Client client : clients) {
            client.checkingAccountProperty().set(DatabaseManager.getCheckingAccountByOwner(client.payeeAddressProperty().get()));
            client.savingAccountProperty().set(DatabaseManager.getSavingAccountByOwner(client.payeeAddressProperty().get()));

            clientsObs.add(client);
        }
    }

    public CheckingAccount getCheckingAccountByOwner(String payeeAddress) {
        return DatabaseManager.getCheckingAccountByOwner(payeeAddress);
    }
    public SavingAccount getSavingAccountByOwner(String payeeAddress) {
        return DatabaseManager.getSavingAccountByOwner(payeeAddress);
    }

    public int depositSavingAccount(String payeeAddress, BigDecimal amount) {
       return DatabaseManager.updateSavingBalance(payeeAddress, amount);
    }

    public int depositCheckingAccount(String payeeAddress, BigDecimal amount) {
        return DatabaseManager.updateCheckingBalance(payeeAddress, amount);
    }

    public enum TransferStatus {
        TRANSFER_SUCCESS,
        RECEIVER_NOT_FOUND,
        INSUFFICIENT_FUNDS,
        TRANSFER_FAILED,
    }
}