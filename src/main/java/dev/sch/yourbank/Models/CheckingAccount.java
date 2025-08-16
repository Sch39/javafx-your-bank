package dev.sch.yourbank.Models;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private final IntegerProperty transactionLimit;

    public CheckingAccount(Integer id, String owner, String accountNumber, BigDecimal balance, int transactionLimit) {
        super(id, owner, accountNumber, balance);
        this.transactionLimit = new SimpleIntegerProperty(this, "transactionLimit",transactionLimit);
    }

    public IntegerProperty transactionLimitProperty() {
        return transactionLimit;
    }
}
