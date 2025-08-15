package dev.sch.yourbank.Utils;

import javafx.animation.PauseTransition;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.function.Consumer;

public class UIHelpers {
    public static void showStatusWithDelay(Label label, String message, double durationInSeconds){
        showStatusWithDelay(label, message, durationInSeconds, null, null);
    }
    public static void showStatusWithDelay(Label label, String message, double durationInSeconds, Consumer<Label> onStart, Consumer<Label> onFinish) {
        if (label == null) {
            System.out.println("label is null");
            return;
        }
        if (label.getProperties().containsKey("pauseTransition")) {
            PauseTransition oldTransition = (PauseTransition) label.getProperties().get("pauseTransition");
            oldTransition.stop();
        }

        if (onStart != null) {
            onStart.accept(label);
        }
        label.setText(message);
        label.setVisible(true);

        PauseTransition transition = new PauseTransition(Duration.seconds(durationInSeconds));
        transition.setOnFinished(event -> {
            if (onFinish != null) {
                onFinish.accept(label);
            }
            label.setText("");
            label.setVisible(false);
        });

        label.getProperties().put("pauseTransition", transition);
        transition.play();
    }
}
