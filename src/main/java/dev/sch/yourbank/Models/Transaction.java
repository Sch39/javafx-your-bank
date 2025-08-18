package dev.sch.yourbank.Models;

import javafx.beans.property.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Transaction {
    private final StringProperty sender;
    private final StringProperty receiver;
    private final ObjectProperty<BigDecimal> amount;
    private final ObjectProperty<LocalDateTime> date;
    private final StringProperty message;

    public Transaction(String sender, String receiver, BigDecimal amount, LocalDateTime date, String message) {
        this.sender =  new SimpleStringProperty(this, "sender", sender);
        this.receiver = new SimpleStringProperty(this, "receiver", receiver);
        this.amount = new SimpleObjectProperty<>(this, "amount", amount);
        this.date = new SimpleObjectProperty<>(this, "date", date);
        this.message = new SimpleStringProperty(this, "message", message);
    }

    public StringProperty getSenderProperty() {
        return sender;
    }
    public StringProperty getReceiverProperty() {
        return receiver;
    }
    public ObjectProperty<BigDecimal> getAmountProperty() {
        return amount;
    }
    public ObjectProperty<LocalDateTime> getDateProperty() {
        return date;
    }
    public StringProperty getMessageProperty() {
        return message;
    }
}
