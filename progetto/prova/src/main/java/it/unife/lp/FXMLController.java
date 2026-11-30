package it.unife.lp;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.beans.binding.When;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class FXMLController implements Initializable {

    @FXML
    private StackPane stackPane;

    @FXML
    private Text text2;

    private ParallelTransition animation;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // 1. Rotazione continua fluida
        RotateTransition rotate = new RotateTransition(Duration.millis(2500), stackPane);
        rotate.setFromAngle(0);
        rotate.setToAngle(360);
        rotate.setInterpolator(Interpolator.EASE_BOTH);

        // 2. Leggera pulsazione (zoom in/out)
        ScaleTransition pulse = new ScaleTransition(Duration.millis(1250), stackPane);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.08);
        pulse.setToY(1.08);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(2);

        // Combina rotazione e pulsazione in parallelo
        animation = new ParallelTransition(rotate, pulse);
        animation.setCycleCount(Animation.INDEFINITE);

        // Aggiorna l'etichetta di stato in modo leggibile
        animation.statusProperty().addListener((obs, oldValue, newValue) -> {
            switch (newValue) {
                case RUNNING:
                    text2.setText("STATO: IN ESECUZIONE");
                    break;
                case PAUSED:
                    text2.setText("STATO: IN PAUSA");
                    break;
                default:
                    text2.setText("STATO: FERMO");
                    break;
            }
        });

        // Colore dinamico del testo (verde smeraldo se attivo, corallo se fermo/in pausa)
        text2.fillProperty().bind(
            new When(animation.statusProperty().isEqualTo(Animation.Status.RUNNING))
                .then(Color.web("#34d399"))
                .otherwise(Color.web("#fb7185"))
        );
    }

    @FXML
    private void handleMouseClick(MouseEvent mouseEvent) {
        handleToggleAnimazione();
    }

    @FXML
    private void handleNuovo() {
        handleResetAnimazione();
        text2.setText("STATO: PRONTO");
    }

    @FXML
    private void handleApri() {
        System.out.println("Apertura file...");
    }

    @FXML
    private void handleEsci() {
        Platform.exit();
    }

    @FXML
    private void handleToggleAnimazione() {
        if (animation.getStatus().equals(Animation.Status.RUNNING)) {
            animation.pause();
        } else {
            animation.play();
        }
    }

    @FXML
    private void handleResetAnimazione() {
        animation.stop();
        stackPane.setRotate(0);
        stackPane.setScaleX(1.0);
        stackPane.setScaleY(1.0);
    }

    @FXML
    private void handleInfo() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Informazioni");
        alert.setHeaderText("JavaFX Shape Studio");
        alert.setContentText("Progetto JavaFX con FXML, CSS e Animazioni - Università di Ferrara");
        alert.showAndWait();
    }
}