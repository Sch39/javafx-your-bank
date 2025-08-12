package dev.sch.yourbank.Models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDate;

public class Client {
    private final StringProperty fName;
    private final StringProperty lName;
    private final StringProperty payeeAddress;
    private final StringProperty password;
    private final ObjectProperty<Account> checkingAccount;
    private final ObjectProperty<Account> savingAccount;
    private final ObjectProperty<LocalDate> dateCreated;

    public Client() {
        this(null, null, null, null, null, null, null);
    }

    public Client(String fName, String lName, String payeeAddress, String password, Account checkingAccount, Account savingAccount,  LocalDate dateCreated) {
        this.fName = new SimpleStringProperty(this, "fName", fName);
        this.lName = new SimpleStringProperty(this, "lName", lName);
        this.payeeAddress = new SimpleStringProperty(this, "payeeAddress", payeeAddress);
        this.password = new SimpleStringProperty(this, "password", password);
        this.checkingAccount = new SimpleObjectProperty<>(this, "checkingAccount", checkingAccount);
        this.savingAccount = new SimpleObjectProperty<>(this, "savingAccount", savingAccount);
        this.dateCreated = new SimpleObjectProperty<>(this, "dateCreated", dateCreated);
    }

    public StringProperty fNameProperty() {
        return fName;
    }

    public StringProperty lNameProperty() {
        return lName;
    }
    public StringProperty payeeAddressProperty() {
        return payeeAddress;
    }
    public StringProperty passwordProperty() {return password;}
    public ObjectProperty<Account> checkingAccountProperty() {
        return checkingAccount;
    }
    public ObjectProperty<Account> savingAccountProperty() {
        return savingAccount;
    }
    public ObjectProperty<LocalDate> dateCreatedProperty() {
        return dateCreated;
    }
}
