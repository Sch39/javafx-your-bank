package dev.sch.yourbank.Controllers;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class SplashController implements Initializable {
    @FXML
    private ImageView logoImage;
    @FXML
    private ProgressBar progressBar;
    @FXML
    private Label loadingText;

    private int totalTasks = 1;
    private int finishedTasks = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void setTotalTasks(int totalTasks) {
        this.totalTasks = totalTasks;
        Platform.runLater(()->{
            progressBar.setVisible(true);
            progressBar.setProgress(0);
            loadingText.setVisible(true);
        });
    }

    public void updateProgress(String message) {
        finishedTasks++;
        double progress = (double) finishedTasks / totalTasks;
        Platform.runLater(()->{
            progressBar.setProgress(progress);
            loadingText.setText(message);
        });
    }

    public void playSplash(Stage splashStage, Runnable onFinish) {
        // Fade In
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), logoImage);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        // Fade Out
        FadeTransition fadeOut = new FadeTransition(Duration.millis(800), logoImage);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setDelay(Duration.seconds(1.5));

        fadeIn.setOnFinished(e -> fadeOut.play());
        fadeOut.setOnFinished(e -> {
            splashStage.close();
            if (onFinish != null) {
                Platform.runLater(onFinish);
            }
        });

        fadeIn.play();
    }
}
