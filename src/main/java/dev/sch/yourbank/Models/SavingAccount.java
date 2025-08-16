package dev.sch.yourbank.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.math.BigDecimal;

public class SavingAccount extends Account {
    private final IntegerProperty withdrawLimit;

    public SavingAccount(Integer id, String owner, String accountNumber, BigDecimal balance, int withdrawLimit) {
        super(id, owner, accountNumber, balance);
        this.withdrawLimit = new SimpleIntegerProperty(this,  "withdrawLimit", withdrawLimit);
    }

    public IntegerProperty withdrawLimitProperty() {
        return withdrawLimit;
    }
}
