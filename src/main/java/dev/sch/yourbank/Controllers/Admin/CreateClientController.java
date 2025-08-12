package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Utils.BCryptUtil;
import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Utils.RupiahFieldUtil;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class CreateClientController implements Initializable {
    public TextField fNameField;
    public TextField lNameField;
    public PasswordField passwordField;
    public CheckBox pAddressCheckBox;
    public TextField pAddressField;
    public VBox checkingAccVBox;
    public CheckBox checkingAccCheckBox;
    public TextField checkingAccBalField;
    public VBox savingsAccVBox;
    public CheckBox savingsAccCheckBox;
    public TextField savingsAccBalField;
    public Button createClientButton;
    public Label errorLabel;
    public Label successLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        checkingAccCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            checkingAccBalField.setDisable(!newValue);
            checkingAccBalField.requestFocus();
        });
        savingsAccCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            savingsAccBalField.setDisable(!newValue);
            savingsAccBalField.requestFocus();
        });
        RupiahFieldUtil.setRupiahFormat(checkingAccBalField);
        RupiahFieldUtil.setRupiahFormat(savingsAccBalField);
        pAddressCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue){
                pAddressField.setText(createPayeeAddress());
            }else {
                pAddressField.setText("");
            }
        });

        createClientButton.setOnAction(event -> {
            createClientAndAccounts();
        });
    }

    private void createClientAndAccounts(){
        createClientButton.setDisable(true);
        errorLabel.setVisible(false);
        successLabel.setVisible(false);

        Task<Boolean> task = new Task<>() {
            @Override
            protected Boolean call() {
                Connection conn = DatabaseManager.getConnection();
                try {
                    String pAddress = pAddressField.getText();
                    String checkingAccNumber = "CHK" + System.currentTimeMillis();
                    double checkingAccBalance = RupiahFieldUtil.getNumericValue(checkingAccBalField);
                    String savingsAccNumber = "SVG" + System.currentTimeMillis();
                    double savingsAccBalance = RupiahFieldUtil.getNumericValue(savingsAccBalField);

                    conn.setAutoCommit(false);
                    try {
                        DatabaseManager.createClient(
                                conn,
                                fNameField.getText(),
                                lNameField.getText(),
                                BCryptUtil.hashPassword(passwordField.getText()),
                                pAddress,
                                LocalDate.now()
                        );
                        DatabaseManager.createCheckingAccount(
                                conn,
                                pAddress,
                                checkingAccNumber,
                                10,
                                checkingAccBalance
                        );
                        DatabaseManager.createSavingAccount(
                                conn,
                                pAddress,
                                savingsAccNumber,
                                50,
                                savingsAccBalance
                        );
                        conn.commit();
                        return true;
                    } catch (SQLException e) {
                        conn.rollback();
                        e.printStackTrace();
                        return false;
                    } finally {
                        conn.setAutoCommit(true);
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };

        task.setOnSucceeded(e -> {
            createClientButton.setDisable(false);
            if (task.getValue()) {
                successLabel.setVisible(true);
                clearFields();
            } else {
                errorLabel.setVisible(true);
            }
        });

        task.setOnFailed(e -> {
            createClientButton.setDisable(false);
            errorLabel.setVisible(true);
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    private String createPayeeAddress(){
        String pAddress = "@"+fNameField.getText();
        pAddress = !lNameField.getText().isEmpty() ? pAddress+lNameField.getText().toUpperCase().charAt(0) : pAddress;
        int numberAcc = DatabaseManager.countDuplicatePayeeAddressWIthPrefix(pAddress);
        pAddress += (numberAcc+1);
        return pAddress;
    }

    private void clearFields() {
        fNameField.clear();
        lNameField.clear();
        passwordField.clear();
        pAddressCheckBox.selectedProperty().set(false);
        pAddressField.clear();
        checkingAccCheckBox.selectedProperty().set(false);
        checkingAccBalField.clear();
        savingsAccCheckBox.selectedProperty().set(false);
        savingsAccBalField.clear();
    }
}
