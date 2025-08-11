package dev.sch.yourbank.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class SavingAccount extends Account {
    private final IntegerProperty withdrawLimit;

    public SavingAccount(String owner, String accountNumber, double balance, int withdrawLimit) {
        super(owner, accountNumber, balance);
        this.withdrawLimit = new SimpleIntegerProperty(this,  "withdrawLimit", withdrawLimit);
    }

    public IntegerProperty withdrawLimitProperty() {
        return withdrawLimit;
    }
}
