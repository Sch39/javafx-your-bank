package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Admin.AdminController;
import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Controllers.Client.ClientMenuController;
import dev.sch.yourbank.Controllers.LoginController;
import dev.sch.yourbank.Controllers.SplashController;
import dev.sch.yourbank.Utils.AppExecutors;
import javafx.application.Platform;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class ViewFactory {

    private final Map<Class<?>, Scene> preloadScenes = new HashMap<>();
    private final Map<Class<?>, Object> sceneControllers = new HashMap<>();
    private final Map<Class<?>, String> sceneTitles = new HashMap<>();
    private final Map<String, AnchorPane> cachedSubviews = new HashMap<>();
    private final ObjectProperty<AnchorPane> selectedClientMenu = new SimpleObjectProperty<>();
    private final ObjectProperty<AnchorPane> selectedAdminMenu = new SimpleObjectProperty<>();
    private Stage primaryStage;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /** Splash + Main Preload */
    public void showSplashScreen(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Splash.fxml"));
            SplashController splashController = new SplashController();
            loader.setController(splashController);
            Scene scene = new Scene(loader.load());
            stage.initStyle(StageStyle.UNDECORATED);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            Map<Class<?>, String> scenesToPreload = Map.of(
                    LoginController.class, "/dev/sch/yourbank/Fxml/Login.fxml",
                    ClientController.class, "/dev/sch/yourbank/Fxml/Client/Client.fxml",
                    AdminController.class, "/dev/sch/yourbank/Fxml/Admin/Admin.fxml"
            );
            sceneTitles.put(LoginController.class, "Login");
            sceneTitles.put(ClientController.class, "Client Windows");
            sceneTitles.put(AdminController.class, "Admin Windows");

            splashController.setTotalTasks(scenesToPreload.size());

            ExecutorService executor = AppExecutors.getPreloadSceneExecutor();
            List<Future<Void>> futures = new ArrayList<>();

            for (Map.Entry<Class<?>, String> entry : scenesToPreload.entrySet()) {
                futures.add(executor.submit(() -> {
                    preloadScene(entry.getKey(), entry.getValue());
                    splashController.updateProgress("Loaded: " + entry.getKey().getSimpleName());
                    return null;
                }));
            }

            splashController.playSplash(stage, () -> {
                waitForPreloadDone(futures);
                switchScene(LoginController.class);
                primaryStage.show();
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Preload Main Scene */
    private void preloadScene(Class<?> clazz, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Object instance = clazz.getDeclaredConstructor().newInstance();
            loader.setController(instance);
            Scene scene = new Scene(loader.load());
            synchronized (preloadScenes) {
                sceneControllers.put(clazz, loader.getController());
                preloadScenes.put(clazz, scene);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Subview lazy-load + cache */
    private AnchorPane loadSubview(String key, String fxmlPath) {
        return cachedSubviews.computeIfAbsent(key, k -> {
            try {
                return FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            } catch (IOException e) {
                e.printStackTrace();
                return new AnchorPane();
            }
        });
    }

    public void setSelectedClientMenu(ClientMenuItem menu) {
        AnchorPane pane = switch (menu) {
            case DASHBOARD -> loadSubview("dashboard", "/dev/sch/yourbank/Fxml/Client/Dashboard.fxml");
            case TRANSACTIONS -> loadSubview("transactions", "/dev/sch/yourbank/Fxml/Client/Transactions.fxml");
            case ACCOUNTS -> loadSubview("accounts", "/dev/sch/yourbank/Fxml/Client/Accounts.fxml");
            default -> null;
        };
        selectedClientMenu.set(pane);
    }

    public ObjectProperty<AnchorPane> getSelectedClientMenuProperty() {
        return selectedClientMenu;
    }

    public enum ClientMenuItem { DASHBOARD, TRANSACTIONS, ACCOUNTS, PROFILE, LOGOUT }

    public void setSelectedAdminMenu(AdminMenuItem menu) {
        AnchorPane pane = switch (menu) {
            case CREATE_CLIENT -> loadSubview("createClient", "/dev/sch/yourbank/Fxml/Admin/CreateClient.fxml");
            case LIST_CLIENTS -> loadSubview("clients", "/dev/sch/yourbank/Fxml/Admin/Clients.fxml");
            case DEPOSIT -> loadSubview("deposit", "/dev/sch/yourbank/Fxml/Admin/Deposit.fxml");
            default -> null;
        };
        selectedAdminMenu.set(pane);
    }

    public ObjectProperty<AnchorPane> getSelectedAdminMenuProperty() {
        return selectedAdminMenu;
    }

    public enum AdminMenuItem { CREATE_CLIENT, LIST_CLIENTS, DEPOSIT, LOGOUT }

    public void switchScene(Class<?> clazz) {
        Scene scene = preloadScenes.get(clazz);
        if (scene == null) {
            throw new IllegalArgumentException("Scene not yet preloaded: " + clazz.getName());
        }

        primaryStage.setScene(scene);
        primaryStage.setTitle(sceneTitles.getOrDefault(clazz, "YourBank"));
        primaryStage.centerOnScreen();
//        primaryStage.show();
        if (clazz == ClientController.class) {
            Platform.runLater(() -> {
                ClientController controller = getController(ClientController.class);
                if (controller != null) {
                    controller.getClientMenuController()
                            .highlightAndSelectMenu(ClientMenuItem.DASHBOARD);
                }
            });
        }else if (clazz == AdminController.class) {
            Platform.runLater(() -> {
                AdminController controller = getController(AdminController.class);
                if (controller != null) {
                    controller.getAdminMenuController()
                            .highlightAndSelectMenu(AdminMenuItem.CREATE_CLIENT);
                }
            });
        }
    }

    public <T> T getController(Class<T> clazz) {
        Object controller = sceneControllers.get(clazz);
        if (controller != null) {
            System.out.println("controller != null");
           return clazz.cast(controller);
        }
        System.out.println("scene == null");
        return null;
    }

    private void waitForPreloadDone(List<Future<Void>> futures) {
        for (Future<Void> f : futures) {
            try { f.get(); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
