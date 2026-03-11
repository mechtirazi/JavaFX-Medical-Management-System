package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if (user.equals("admin") && pass.equals("admin")) {
            NavbarController.setUserRole("admin"); // Ajout pour admin
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/gestionPatient.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Gestion des Patients");
            } catch (Exception e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage());
                alert.showAndWait();
            }
        } else if (user.equals("med") && pass.equals("med")) {
            NavbarController.setUserRole("med"); // Ajout pour médecin
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/medecin.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Espace Médecin");
            } catch (Exception e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage());
                alert.showAndWait();
            }
        } else if (user.equals("inf") && pass.equals("inf")) {
            NavbarController.setUserRole("inf"); // Ajout pour infirmier
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/infermiere.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Espace Médecin");
            } catch (Exception e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage());
                alert.showAndWait();
            }
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Identifiants invalides !");
            alert.showAndWait();
        }
    }
}