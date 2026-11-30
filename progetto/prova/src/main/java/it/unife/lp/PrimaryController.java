package it.unife.lp;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class PrimaryController {

    @FXML
    private void handleNuovo() {
        System.out.println("Nuovo file creato");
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
    private void handleCopia() {
        // Logica copia
    }

    @FXML
    private void handleIncolla() {
        // Logica incolla
    }

    @FXML
    private void handleInfo() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Informazioni");
        alert.setHeaderText(null);
        alert.setContentText("Applicazione JavaFX - Università di Ferrara");
        alert.showAndWait();
    }
}