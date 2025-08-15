package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Controllers.LoginController;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.ViewFactory;
import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

public class ClientMenuController implements Initializable {

    public Button dashboardItem;
    public Button transactionItem;
    public Button accountItem;
    public Button profileItem;
    public Button logoutItem;

    private List<Button> menuButtons;
    private Runnable onLogoutRequest;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        menuButtons = Arrays.asList(
                dashboardItem,
                transactionItem,
                accountItem,
                profileItem,
                logoutItem
        );

        menuButtons.forEach(b -> b.setMaxWidth(Double.MAX_VALUE));

        setupMenuEvents();

//        Platform.runLater(() -> selectMenu(dashboardItem, ViewFactory.ClientMenuItem.DASHBOARD)); //set selected item saat login
    }

    private void setupMenuEvents() {
        dashboardItem.setOnAction(evt ->
                selectMenu(dashboardItem, ViewFactory.ClientMenuItem.DASHBOARD));

        transactionItem.setOnAction(evt ->
                selectMenu(transactionItem, ViewFactory.ClientMenuItem.TRANSACTIONS));

        accountItem.setOnAction(evt ->
                selectMenu(accountItem, ViewFactory.ClientMenuItem.ACCOUNTS));

        profileItem.setOnAction(evt ->
                selectMenu(profileItem, ViewFactory.ClientMenuItem.PROFILE));

        logoutItem.setOnAction(evt ->
        {
            selectMenu(logoutItem, ViewFactory.ClientMenuItem.LOGOUT);
            onLogout();
            if (onLogoutRequest != null) {
                onLogoutRequest.run();
            }
        });
    }

    private void selectMenu(Button selectedButton, ViewFactory.ClientMenuItem menuItem) {
        menuButtons.forEach(b -> {
            if(b!=selectedButton) {
                b.getStyleClass().remove("selected");
            }
        });

        if (!selectedButton.getStyleClass().contains("selected")) {
            Platform.runLater(() -> {
            selectedButton.getStyleClass().add("selected");

            });
        }

        Model.getInstance().getViewFactory().setSelectedClientMenu(menuItem);
        System.out.println("Navigating to: " + menuItem);
    }

    public void highlightAndSelectMenu(ViewFactory.ClientMenuItem menuItem) {
        Button targetButton = switch (menuItem){
            case DASHBOARD -> dashboardItem;
            case TRANSACTIONS -> transactionItem;
            case ACCOUNTS -> accountItem;
            case PROFILE -> profileItem;
            case LOGOUT -> logoutItem;
            default -> null;
        };
        if (targetButton != null) {
            selectMenu(targetButton, menuItem);
        }
    }

    private void onLogout() {
        Model.getInstance()
                        .clearClientLoginSession();
        Model.getInstance()
                .getViewFactory()
                .switchScene(LoginController.class);
    }

    public void setOnLogoutRequest(Runnable onLogoutRequest) {
        this.onLogoutRequest = onLogoutRequest;
    }
}
