package dev.sch.yourbank.Models;

import javafx.beans.property.*;

public class Admin {
    private final ObjectProperty<Long> id;
    private final StringProperty username;
    private final StringProperty fName;
    private final StringProperty lName;

    public Admin(){
        this(null, null,null,null);
    }
    public Admin(Long id, String fName, String lName, String username) {
        this.id = new SimpleObjectProperty<>(this, "id", id);
        this.fName =  new SimpleStringProperty(this, "fName", fName);
        this.lName =  new SimpleStringProperty(this, "lName", lName);
        this.username =  new SimpleStringProperty(this, "username", username);
    }

    public ObjectProperty<Long> idProperty() {
        return this.id;
    }
    public StringProperty  fNameProperty() {
        return this.fName;
    }
    public StringProperty  lNameProperty() {
        return this.lName;
    }
    public StringProperty  usernameProperty() {
        return this.username;
    }
}
