package dev.sch.yourbank.Controllers;

import dev.sch.yourbank.Utils.UIHelpers;
import dev.sch.yourbank.Utils.Validators;
import dev.sch.yourbank.components.DelayedPasswordFieldWithEye;
import dev.sch.yourbank.Controllers.Admin.AdminController;
import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.AccountType;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public ChoiceBox<AccountType> accountChoiceBox;
    public TextField payeeAddressField;
    public DelayedPasswordFieldWithEye passwordField;
    public Button submitButton;
    public Label payeeAddressLabel;

    public Label loginMessage;
    public Label payeeAddressState;
    public Label passwordState;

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
            oSubmit();
        });
    }

    private void oSubmit(){
        if (!Validators.isNotEmpty(payeeAddressField.getText())) {
            if (accountChoiceBox.getValue() == AccountType.CLIENT) {
                UIHelpers.showStatusWithDelay(payeeAddressState, "Payee Address can't empty", 1.5);
                return;
            }
            UIHelpers.showStatusWithDelay(payeeAddressState, "Username can't empty", 1.5);
            return;
        }
        if (!Validators.isNotEmpty(passwordField.getPassword())) {
            UIHelpers.showStatusWithDelay(passwordState, "Password can't empty", 1.5);
            return;
        }

        AccountType selectedType = accountChoiceBox.getValue();
        if (selectedType == null) {
            UIHelpers.showStatusWithDelay(loginMessage, "Please Select Account Type", 1.5);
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
                UIHelpers.showStatusWithDelay(loginMessage, "PayeeAddress or password are incorrect!", 2, label -> {
                    label.getStyleClass().remove("label-success");
                    label.getStyleClass().add("label-danger");
                },label -> {
                    label.getStyleClass().remove("label-danger");
                });
            }
        } else {
            Model.getInstance()
                    .loginAdmin(payeeAddressField.getText(), passwordField.getPassword());
            if (Model.getInstance().isAdminLoggedIn()){
                Model.getInstance().getViewFactory().switchScene(AdminController.class);
            }else {
                UIHelpers.showStatusWithDelay(loginMessage, "Username or password are incorrect!", 2, label -> {
                    label.getStyleClass().remove("label-success");
                    label.getStyleClass().add("label-danger");
                },label -> {
                    label.getStyleClass().remove("label-danger");
                });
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

    public Label loginMessageProperty() {
        return loginMessage;
    }
}
