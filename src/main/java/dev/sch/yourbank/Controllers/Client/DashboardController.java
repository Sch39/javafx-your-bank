package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Models.Transaction;
import dev.sch.yourbank.Utils.*;
import dev.sch.yourbank.Views.TransactionListviewCellFactory;
import javafx.beans.binding.Bindings;
import javafx.concurrent.Task;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.math.BigDecimal;
import java.net.URL;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    public Label dateLabel;
    public Label checkingAccNumber;
    public Label checkingBalance;
    public Label savingsAccNumber;
    public Label savingsBalance;
    public Label incomeLabel;
    public Label expensesLabel;
    public ListView<Transaction> transactionListView;
    public TextField payeeAddressField;
    public TextField amountField;
    public TextArea messageArea;
    public Button sendMoneyButton;
    public Text welcomeText;
    public Label payeeAddressState;
    public Label amountState;
    public Label sendMoneyState;

    private static final NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        bind();
    }

    public void bind() {
        dateLabel.setText("Today, " + LocalDate.now());

        // Checking Account
        checkingAccNumber.textProperty().bind(
                Bindings.selectString(Model.getInstance().clientProperty(), "checkingAccount", "accountNumber")
        );
        checkingBalance.textProperty().bind(
                CurrencyFormatter.asRupiah(
                        Bindings.select(Model.getInstance().clientProperty(), "checkingAccount", "balance")
                )
        );

        // Saving Account
        savingsAccNumber.textProperty().bind(
                Bindings.selectString(Model.getInstance().clientProperty(), "savingAccount", "accountNumber")
        );
        savingsBalance.textProperty().bind(
                CurrencyFormatter.asRupiah(
                        Bindings.select(Model.getInstance().clientProperty(), "savingAccount", "balance")
                )
        );

        // Welcome text
        welcomeText.textProperty().bind(
                Bindings.concat("Hi, ").concat(
                        Bindings.selectString(Model.getInstance().clientProperty(), "fName")
                )
        );

        transactionListView.setItems(Model.getInstance().getLatestTransactions());
        transactionListView.setCellFactory(c->new TransactionListviewCellFactory());

        RupiahFieldUtil.setRupiahFormat(amountField);
        sendMoneyButton.setOnAction(event -> onSendMoney());

        BigDecimal[] summary = getSummary(Model.getInstance().clientProperty().get().payeeAddressProperty().get());
        incomeLabel.setText("+ " + rupiahFormat.format(summary[0]));
        expensesLabel.setText("- " + rupiahFormat.format(summary[1]));

        Model.getInstance()
                .clientProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        BigDecimal[] summaryResult = getSummary(newValue.payeeAddressProperty().get());
                        incomeLabel.setText("+ " + rupiahFormat.format(summaryResult[0]));
                        expensesLabel.setText("- " + rupiahFormat.format(summaryResult[1]));
                    }
                });
    }

    private BigDecimal[] getSummary(String currentPayeeAddress) {
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;
        for (Transaction transaction : Model.getInstance().getAllTransactions()) {
            if (transaction.getSenderProperty().get().equals(currentPayeeAddress)) {
               expenses = expenses.add(transaction.getAmountProperty().getValue());
            }else {
                income = income.add(transaction.getAmountProperty().get());
            }
        }

        return new BigDecimal[]{income,expenses};
    }

    public void onSendMoney(){
        if (!Validators.isNotEmpty(payeeAddressField.getText())) {
            UIHelpers.showStatusWithDelay(payeeAddressState, "Can't empty!", 1.5);
            return;
        }
        if (!Validators.isNotEmpty(amountField.getText())) {
            UIHelpers.showStatusWithDelay(amountState, "Can't empty!", 1.5);
            return;
        }
        if (!Validators.isGreaterThanZero(RupiahFieldUtil.getBigDecimalValue(amountField))){
            UIHelpers.showStatusWithDelay(amountState, "Should greater than 0!", 1.5);
            return;
        }
        String senderPayee = Model.getInstance().getClient().payeeAddressProperty().get();
        String receiverPayee = payeeAddressField.getText();
        if (senderPayee.equals(receiverPayee)) {
            UIHelpers.showStatusWithDelay(payeeAddressState, "Can't same with sender payee address!", 1.5);

            return;
        }

        sendMoneyButton.setDisable(true);

        Task<Model.TransferStatus> task = new Task<>() {
            @Override
            protected Model.TransferStatus call() throws Exception {
                return Model.getInstance().transferMoney(
                        senderPayee,
                        receiverPayee,
                        RupiahFieldUtil.getBigDecimalValue(amountField),
                        messageArea.getText()
                );
            }
        };

        task.setOnSucceeded(event -> {
            System.out.println("task value: " + task.getValue());
            switch (task.getValue()) {
                case TRANSFER_SUCCESS:{
                    sendMoneyState.getStyleClass().clear();
                    sendMoneyState.getStyleClass().add("label-success");
                    UIHelpers.showStatusWithDelay(sendMoneyState, "Success!", 1.5);

                    Model.getInstance()
                                    .refreshClientData();
                    payeeAddressField.clear();
                    amountField.clear();
                    messageArea.clear();
                    break;
                }
                case RECEIVER_NOT_FOUND:{
                    sendMoneyState.getStyleClass().clear();
                    sendMoneyState.getStyleClass().add("label-danger");
                    UIHelpers.showStatusWithDelay(sendMoneyState, "Receiver payee address not found!", 1.5);
                    break;
                }
                case INSUFFICIENT_FUNDS:{
                    sendMoneyState.getStyleClass().clear();
                    sendMoneyState.getStyleClass().add("label-danger");
                    UIHelpers.showStatusWithDelay(sendMoneyState, "Balance not enough to send money!", 1.5);
                    break;
                }
                default:{
                    sendMoneyState.getStyleClass().clear();
                    sendMoneyState.getStyleClass().add("label-danger");
                    UIHelpers.showStatusWithDelay(sendMoneyState, "Transfer failed!", 1.5);
                    break;
                }
            }

            sendMoneyButton.setDisable(false);
        });

        task.setOnFailed(event -> {
            Throwable ex = task.getException();
            sendMoneyState.getStyleClass().clear();
            sendMoneyState.getStyleClass().add("label-danger");
            UIHelpers.showStatusWithDelay(sendMoneyState, "Error found: "+ex.getMessage(), 1.5);
            ex.printStackTrace();
            sendMoneyButton.setDisable(false);
        });

        AppExecutors.getDBExecutor().execute(task);
    }

}
