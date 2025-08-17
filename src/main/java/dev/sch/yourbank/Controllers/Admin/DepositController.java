package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Client;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Utils.RupiahFieldUtil;
import dev.sch.yourbank.Utils.UIHelpers;
import dev.sch.yourbank.Views.ClientListviewCellFactory;
import dev.sch.yourbank.Views.DepositClientListviewCellFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;

public class DepositController implements Initializable {
    public TextField payeeAddressField;
    public Button searchButton;
    public VBox resultContainer;
    public ListView<Client> resultListView;
    public TextField amountField;
    public Button depositButton;

    public ChoiceBox<AccountDepositType> depositChoiceBox = new ChoiceBox<>();
    public Label searchStatusLabel;
    public Label depositStatusLabel;
    private ObservableList<Client> clients =  FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        searchButton.setOnAction(event -> onSearchButtonClick());
        depositButton.setDisable(true);
        depositButton.setOnAction(event -> {
            onDepositButtonClick();
        });
        depositChoiceBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            depositButton.setDisable(newValue == null);
        });
        RupiahFieldUtil.setRupiahFormat(amountField);
    }

    private void onSearchButtonClick() {
        searchButton.setDisable(true);
        clients.clear();
        depositChoiceBox.setValue(null);
        depositStatusLabel.setVisible(false);
        clients.addAll(Model.getInstance().getClientsSearchedObs(payeeAddressField.getText()));
        if (!clients.isEmpty()) {
            resultListView.setItems(clients);
            resultListView.setCellFactory(c->new DepositClientListviewCellFactory(this));
            searchStatusLabel.setVisible(false);
        }else {
            searchStatusLabel.setVisible(true);
            searchStatusLabel.setText("No records found");
            searchStatusLabel.getStyleClass().clear();
            searchStatusLabel.getStyleClass().add("status-error");
        }
        searchButton.setDisable(false);
        resultContainer.requestFocus();
    }

    private void onDepositButtonClick() {
        depositButton.setDisable(true);
        if (depositChoiceBox.getValue() != null) {
            BigDecimal amount = new BigDecimal(RupiahFieldUtil.getNumericValue(amountField));
            int status = 0;
            if (depositChoiceBox.getValue() == AccountDepositType.CHECKING) {
                status = Model.getInstance()
                        .depositCheckingAccount(payeeAddressField.getText(), amount);
            }else if (depositChoiceBox.getValue() == AccountDepositType.SAVING){
               status = Model.getInstance().depositSavingAccount(payeeAddressField.getText(), amount);
            }
        if (status==1){
            depositStatusLabel.getStyleClass().clear();
            depositStatusLabel.getStyleClass().add("status-success");
            UIHelpers.showStatusWithDelay(depositStatusLabel, "Deposited Successfully", 1.5, star->{}, finish->{
                depositButton.setDisable(false);
                amountField.clear();
                onSearchButtonClick();
            });
        }else if (status==0) {
            depositStatusLabel.getStyleClass().clear();
            depositStatusLabel.getStyleClass().add("status-error");
            UIHelpers.showStatusWithDelay(depositStatusLabel, "Deposited Failed", 1.5, star->{}, finish->{
                depositButton.setDisable(false);
                amountField.clear();
                onSearchButtonClick();
            });
        }
        }

        resultContainer.requestFocus();
    }

    public enum AccountDepositType {
        SAVING,
        CHECKING
    }
}
