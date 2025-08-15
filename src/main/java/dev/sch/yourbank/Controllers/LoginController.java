package dev.sch.yourbank.Controllers;

import dev.sch.yourbank.components.DelayedPasswordFieldWithEye;
import dev.sch.yourbank.Controllers.Admin.AdminController;
import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.AccountType;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public ChoiceBox<AccountType> accountChoiceBox;
    public TextField payeeAddressField;
    public DelayedPasswordFieldWithEye passwordField;
    public Button submitButton;
    public Text errorMessage;
    public Label payeeAddressLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        passwordField.setRevealDelay(1.2);
        accountChoiceBox.setItems(FXCollections.observableArrayList(AccountType.CLIENT, AccountType.ADMIN));
        accountChoiceBox.setValue(Model.getInstance().getAccountType());
        accountChoiceBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            setFieldAndLabelBasedAccountType(newValue);
            Model.getInstance().setAccountType(newValue);
        });
        setFieldAndLabelBasedAccountType(accountChoiceBox.getValue());
        submitButton.setOnAction(event -> {
            onLogin();
        });
    }

    private void onLogin(){
        AccountType selectedType = accountChoiceBox.getValue();
        if (selectedType == null) {
            errorMessage.setText("Please select account type!");
            return;
        }

        if (selectedType == AccountType.CLIENT) {
            Model.getInstance()
                    .loginClient(payeeAddressField.getText(), passwordField.getPassword());

            if (Model.getInstance().isClientLoggedIn()){
                Model.getInstance()
                        .getViewFactory()
                        .switchScene(ClientController.class);
            }else {
                errorMessage.setText("PayeeAddress and password are incorrect!");
                errorMessage.setVisible(true);
                PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
                delay.setOnFinished(event -> {
                    errorMessage.setVisible(false);
                    errorMessage.setText(null);
                });
                delay.play();
            }
        } else {
            Model.getInstance()
                    .loginAdmin(payeeAddressField.getText(), passwordField.getPassword());
            if (Model.getInstance().isAdminLoggedIn()){
                Model.getInstance().getViewFactory().switchScene(AdminController.class);
            }else {
                errorMessage.setText("Username and password are incorrect!");
                errorMessage.setVisible(true);
                PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
                delay.setOnFinished(event -> {
                    errorMessage.setVisible(false);
                    errorMessage.setText(null);
                });
                delay.play();
            }
        }
    }

    private void setFieldAndLabelBasedAccountType(AccountType accountType) {
        if (accountType == AccountType.CLIENT) {
            payeeAddressLabel.setText("Payee Address");
            payeeAddressField.setPromptText("Enter your payee address");
        }else  {
            payeeAddressLabel.setText("Username");
            payeeAddressField.setPromptText("Enter your username");
        }
    }

    public void requestFocusPayeeAddress(MouseEvent mouseEvent) {
        payeeAddressField.requestFocus();
    }
    public void requestFocusPasswordField(MouseEvent mouseEvent) {
        passwordField.getChildren().getFirst().requestFocus();
    }
    public void requestFocusAccountType(MouseEvent mouseEvent) {
        accountChoiceBox.show();
    }
}
