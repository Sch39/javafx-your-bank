package dev.sch.yourbank.Controllers;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.AccountType;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public ChoiceBox<AccountType> accountChoiceBox;
    public TextField emailField;
    public PasswordField passwordField;
    public Button submitButton;
    public Text errorMessage;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        accountChoiceBox.setItems(FXCollections.observableArrayList(AccountType.CLIENT, AccountType.ADMIN));
        accountChoiceBox.setValue(AccountType.CLIENT);
        submitButton.setOnAction(event -> {
            onLogin();
//            Model.getInstance().getViewFactory().closeStage(
//                    (Stage) submitButton.getScene().getWindow()
//            );
        });
    }

    private void onLogin(){
        AccountType selectedType = accountChoiceBox.getValue();
        if (selectedType == null) {
            errorMessage.setText("Please select account type!");
            return;
        }

        switch (selectedType) {
            case CLIENT -> Model.getInstance().getViewFactory().showClientWindow();
            case ADMIN -> Model.getInstance().getViewFactory().showAdminWindow();
        }
    }
}
