package dev.sch.yourbank.components;

import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;

public class DelayedPasswordFieldWithEye extends HBox {
    private final TextField typingField = new TextField();
    private final Button eyeButton = new Button();
    private final StringBuilder realPassword = new StringBuilder();

    private PauseTransition hideTimer;
    private double revealDelay = 0.8;
    private boolean showingAll = false;
    private final char maskChar = '●';
    private boolean updatingText = false;

    public DelayedPasswordFieldWithEye() {
        super(5);
        setAlignment(Pos.CENTER_LEFT);

        FontIcon eyeIcon = new FontIcon("far-eye");
        eyeIcon.setIconSize(16);
        eyeIcon.maxWidth(16);
        eyeButton.setGraphic(eyeIcon);
        eyeButton.setFocusTraversable(false);
        eyeButton.setOnAction(e -> {
            typingField.requestFocus();
            toggleShowAll();
        });

        typingField.setPromptText("Enter password...");
        HBox.setHgrow(typingField, Priority.ALWAYS);

        getChildren().addAll(typingField, eyeButton);

        typingField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (updatingText) return;

            int oldRealLength = realPassword.length();
            int newRealLength = newVal.length();

            if (showingAll) {
                realPassword.setLength(0);
                realPassword.append(newVal);
                return;
            }

            if (newRealLength > oldRealLength) {
                int addedLength = newRealLength - oldRealLength;
                String addedChars = newVal.substring(oldRealLength, newRealLength);
                realPassword.append(addedChars);
            } else if (newRealLength < oldRealLength) {
                realPassword.setLength(newRealLength);
            }

            showMaskedWithLastChar();
            restartHideTimer();
        });
    }

    private void restartHideTimer() {
        if (hideTimer != null) hideTimer.stop();
        hideTimer = new PauseTransition(Duration.seconds(revealDelay));
        hideTimer.setOnFinished(e -> maskAll());
        hideTimer.play();
    }

    private void showMaskedWithLastChar() {
        updatingText = true;
        String display;
        if (realPassword.length() > 0) {
            display = String.valueOf(maskChar).repeat(realPassword.length() - 1) + realPassword.charAt(realPassword.length() - 1);
        } else {
            display = "";
        }
        typingField.setText(display);
        typingField.positionCaret(display.length());
        updatingText = false;
    }

    private void maskAll() {
        updatingText = true;
        String masked = String.valueOf(maskChar).repeat(realPassword.length());
        typingField.setText(masked);
        typingField.positionCaret(masked.length());
        updatingText = false;
    }

    private void toggleShowAll() {
        showingAll = !showingAll;
        updatingText = true;

        if (showingAll) {
            typingField.setText(realPassword.toString());
            ((FontIcon) eyeButton.getGraphic()).setIconLiteral("far-eye-slash");
            typingField.getStyleClass().remove("masked-field");
        } else {
            maskAll();
            ((FontIcon) eyeButton.getGraphic()).setIconLiteral("far-eye");
            typingField.getStyleClass().add("masked-field");
        }
        typingField.positionCaret(typingField.getText().length());
        updatingText = false;
    }

    public String getPassword() {
        return realPassword.toString();
    }

    public void clearPassword() {
        realPassword.setLength(0);
        typingField.clear();
    }

    public void setRevealDelay(double seconds) {
        this.revealDelay = seconds;
    }
}