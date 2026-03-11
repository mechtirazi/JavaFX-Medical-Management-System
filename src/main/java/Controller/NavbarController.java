package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.net.URL;


public class NavbarController {
    @FXML private Button btnPatients;
    @FXML private Button btnMedicaments;
    @FXML private Button btnPatientMedicaments;
    @FXML private Button btnPersonel;

    // Store the current user role
    private static String currentUserRole = "admin"; // Default to admin

    public static void setUserRole(String role) {
        currentUserRole = role;
    }

    @FXML
    public void initialize() {
        // Hide personnel button if user is a doctor
        if ("med".equals(currentUserRole)) {
            btnPersonel.setVisible(false);
            btnPersonel.setManaged(false);
        }
    }

    @FXML
    private void goToPatientView() {
        loadView("/com/example/projet/gestionPatient.fxml", "Gestion des Patients", btnPatients);
    }

    @FXML
    private void goToMedicamentView() {
        loadView("/com/example/projet/medicament.fxml", "Gestion des Médicaments", btnMedicaments);
    }

    @FXML
    private void goToPatientMedView() {
        loadView("/com/example/projet/PatientMed.fxml", "Gestion des Médicaments par Patient", btnPatientMedicaments);
    }

    @FXML
    private void goPersonel() {
        loadView("/com/example/projet/Personnellle.fxml", "Gestion de Personnel", btnPersonel);
    }

    private void loadView(String fxmlPath, String title, Button sourceButton) {
        try {
            URL fxmlUrl = getClass().getResource(fxmlPath);
            if (fxmlUrl == null) {
                showError("Fichier FXML introuvable: " + fxmlPath);
                return;
            }

            Parent root = FXMLLoader.load(fxmlUrl);
            Stage stage = (Stage) sourceButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur lors du chargement: " + e.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}