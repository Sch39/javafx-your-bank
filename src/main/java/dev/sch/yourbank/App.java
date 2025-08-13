package dev.sch.yourbank;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Utils.AppExecutors;
import dev.sch.yourbank.Utils.DatabaseManager;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.util.Objects;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Image appIcon = new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("Images/app-icon.png"))
        );
        primaryStage.getIcons().add(appIcon);
        Model.getInstance().getViewFactory().setPrimaryStage(primaryStage);
        Model.getInstance()
                .getViewFactory()
                .showSplashScreen(new Stage());

    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void stop() throws Exception {
        System.out.println("shutting down application");
        AppExecutors.setDBShutdownCallback(()->{
            System.out.println("closing db connection");
            DatabaseManager.closeConnection();
        });
        AppExecutors.shutdownDBExecutor();
        super.stop();
    }
}
