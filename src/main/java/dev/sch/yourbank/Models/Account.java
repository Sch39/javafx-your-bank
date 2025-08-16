package dev.sch.yourbank.Models;

import javafx.beans.property.*;

import java.math.BigDecimal;

public abstract class Account {
    private final IntegerProperty id;
    private final StringProperty owner;
    private final StringProperty accountNumber;
    private final ObjectProperty<BigDecimal> balance;

    public Account(Integer id, String owner, String accountNumber, BigDecimal balance) {
        this.id = new SimpleIntegerProperty(this, "id", id);
        this.owner = new SimpleStringProperty(this, "owner", owner);
        this.accountNumber = new SimpleStringProperty(this, "accountNumber", accountNumber);
        this.balance = new SimpleObjectProperty<>(this, "balance", balance);
    }

    public StringProperty ownerProperty() {
        return owner;
    }
    public StringProperty accountNumberProperty() {
        return accountNumber;
    }
    public ObjectProperty<BigDecimal> balanceProperty() {
        return balance;
    }
    public IntegerProperty idProperty() {
        return id;
    }
}
