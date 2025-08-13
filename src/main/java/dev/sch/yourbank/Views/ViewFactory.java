package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Admin.AdminController;
import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Controllers.LoginController;
import dev.sch.yourbank.Controllers.SplashController;
import dev.sch.yourbank.Utils.AppExecutors;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class ViewFactory {
    private final Map<Class<?>, Scene> preloadScenes = new HashMap<>();

    private final Map<String, AnchorPane> preloadSubviews = new HashMap<>();

    // Property menu
    private final ObjectProperty<AnchorPane> selectedClientMenu = new SimpleObjectProperty<>();
    private final ObjectProperty<AnchorPane> selectedAdminMenu = new SimpleObjectProperty<>();

    private Stage primaryStage;

    public ViewFactory() {}

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /*
     * Splash Screen + Preload
     */
    public void showSplashScreen(Stage stage) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Splash.fxml"));
        SplashController splashController = new SplashController();
        loader.setController(splashController);

        try {
            Scene scene = new Scene(loader.load());
            stage.initStyle(StageStyle.UNDECORATED);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            HashMap<Class<?>, String> scenesToPreload = new HashMap<>() {{
                put(LoginController.class, "/dev/sch/yourbank/Fxml/Login.fxml");
                put(ClientController.class, "/dev/sch/yourbank/Fxml/Client/Client.fxml");
                put(AdminController.class, "/dev/sch/yourbank/Fxml/Admin/Admin.fxml");
            }};

            HashMap<String, String> subviewsToPreload = new HashMap<>() {{
                // Client
                put("dashboard", "/dev/sch/yourbank/Fxml/Client/Dashboard.fxml");
                put("transactions", "/dev/sch/yourbank/Fxml/Client/Transactions.fxml");
                put("accounts", "/dev/sch/yourbank/Fxml/Client/Accounts.fxml");

                // Admin
                put("createClient", "/dev/sch/yourbank/Fxml/Admin/CreateClient.fxml");
                put("clients", "/dev/sch/yourbank/Fxml/Admin/Clients.fxml");
                put("deposit", "/dev/sch/yourbank/Fxml/Admin/Deposit.fxml");
            }};

            int totalTasks = scenesToPreload.size() + subviewsToPreload.size();
            splashController.setTotalTasks(totalTasks);

            ExecutorService executorService = AppExecutors.getPreloadSceneExecutor();
            List<Future<Void>> futures = new ArrayList<>();

            for (Map.Entry<Class<?>, String> entry : scenesToPreload.entrySet()) {
                futures.add(executorService.submit(() -> {
                    preloadScene(entry.getKey(), entry.getValue());
                    splashController.updateProgress("Loaded: " + entry.getKey().getSimpleName());
                    return null;
                }));
            }

            for (Map.Entry<String, String> entry : subviewsToPreload.entrySet()) {
                futures.add(executorService.submit(() -> {
                    preloadSubview(entry.getKey(), entry.getValue());
                    splashController.updateProgress("Loaded subview: " + entry.getKey());
                    return null;
                }));
            }

            splashController.playSplash(stage, () -> {
                waitForPreloadDone(futures);
                primaryStage.setScene(preloadScenes.get(LoginController.class));
                primaryStage.centerOnScreen();
                primaryStage.show();
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * Preload Scene Utama
     */
    private void preloadScene(Class<?> clazz, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setController(clazz.getDeclaredConstructor().newInstance());
            Scene scene = new Scene(loader.load());
            synchronized (preloadScenes) {
                preloadScenes.put(clazz, scene);
            }
            System.out.println("Preload scene: " + clazz.getSimpleName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
     * Preload Sub-view
     */
    private void preloadSubview(String key, String fxmlPath) {
        try {
            AnchorPane pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            synchronized (preloadSubviews) {
                preloadSubviews.put(key, pane);
            }
            System.out.println("Preload subview: " + key);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * Tunggu preload selesai
     */
    private void waitForPreloadDone(List<Future<Void>> futures) {
        for (Future<Void> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /*
     * Client Section
     */
    public AnchorPane getDashboardView() {
        return preloadSubviews.getOrDefault("dashboard",
                loadOnDemand("/dev/sch/yourbank/Fxml/Client/Dashboard.fxml"));
    }

    public AnchorPane getTransactionView() {
        return preloadSubviews.getOrDefault("transactions",
                loadOnDemand("/dev/sch/yourbank/Fxml/Client/Transactions.fxml"));
    }

    public AnchorPane getAccountView() {
        return preloadSubviews.getOrDefault("accounts",
                loadOnDemand("/dev/sch/yourbank/Fxml/Client/Accounts.fxml"));
    }

    public void setSelectedClientMenu(ClientMenuItem menuItem) {
        AnchorPane result = switch (menuItem) {
            case TRANSACTIONS -> getTransactionView();
            case ACCOUNTS -> getAccountView();
            case PROFILE, LOGOUT -> null;
            default -> getDashboardView();
        };
        this.selectedClientMenu.set(result);
    }

    public ObjectProperty<AnchorPane> getSelectedClientMenuProperty() {
        return this.selectedClientMenu;
    }

    public enum ClientMenuItem {
        DASHBOARD,
        TRANSACTIONS,
        ACCOUNTS,
        PROFILE,
        LOGOUT
    }

    /*
     * Admin Section
     */
    public AnchorPane getCreateClientView() {
        return preloadSubviews.getOrDefault("createClient",
                loadOnDemand("/dev/sch/yourbank/Fxml/Admin/CreateClient.fxml"));
    }

    public AnchorPane getClientsView() {
        return preloadSubviews.getOrDefault("clients",
                loadOnDemand("/dev/sch/yourbank/Fxml/Admin/Clients.fxml"));
    }

    public AnchorPane getDepositView() {
        return preloadSubviews.getOrDefault("deposit",
                loadOnDemand("/dev/sch/yourbank/Fxml/Admin/Deposit.fxml"));
    }

    public void setSelectedAdminMenu(AdminMenuItem menuItem) {
        AnchorPane result = switch (menuItem) {
            case LIST_CLIENTS -> getClientsView();
            case DEPOSIT -> getDepositView();
            case LOGOUT -> null;
            default -> getCreateClientView();
        };
        this.selectedAdminMenu.set(result);
    }

    public ObjectProperty<AnchorPane> getSelectedAdminMenuProperty() {
        return this.selectedAdminMenu;
    }

    public enum AdminMenuItem {
        CREATE_CLIENT,
        LIST_CLIENTS,
        DEPOSIT,
        LOGOUT
    }

    /*
     * Utils
     */
    private AnchorPane loadOnDemand(String fxmlPath) {
        try {
            return FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
        } catch (IOException e) {
            e.printStackTrace();
            return new AnchorPane();
        }
    }

    private void createStage(FXMLLoader loader, String title) {
        if (primaryStage == null) {
            primaryStage = new Stage();
        }
        try {
            Scene scene = new Scene(loader.load());
            primaryStage.getIcons().clear();
            primaryStage.getIcons().add(new Image(
                    Objects.requireNonNull(getClass().getResourceAsStream("/dev/sch/yourbank/Images/app-icon.png"))));
            primaryStage.setScene(scene);
            primaryStage.setTitle(title);
            primaryStage.centerOnScreen();
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void closeStage(Stage stage) {
        stage.close();
    }

    public void switchScene(Class<?> controllerClass) {
        primaryStage.setScene(preloadScenes.get(controllerClass));
        primaryStage.centerOnScreen();
    }
}
