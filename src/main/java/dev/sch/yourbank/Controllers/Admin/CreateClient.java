package dev.sch.yourbank.Controllers.Admin;

import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class CreateClient implements Initializable {
    public TextField fNameField;
    public TextField lNameField;
    public PasswordField passwordField;
    public CheckBox pAddressCheckBox;
    public TextField pAddressField;
    public CheckBox checkingAccCheckBox;
    public VBox checkingAccVBox;
    public TextField checkingAccBalField;
    public CheckBox savingsAccCheckBox;
    public VBox savingsAccVBox;
    public TextField savingsAccBalField;
    public Button createClientButton;
    public Label errorLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
