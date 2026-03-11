package Controller;

import dao.PersonnelDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Personnel;

public class PersonnelleController {
    @FXML
    private TextField cinField;
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField loginField;
    @FXML
    private TextField fonctionField;
    @FXML
    private PasswordField passwordField;

    @FXML private TableView<Personnel> tableView;
    @FXML private TableColumn<Personnel, String> colCin;
    @FXML private TableColumn<Personnel, String> colNom;
    @FXML private TableColumn<Personnel, String> colPrenom;
    @FXML private TableColumn<Personnel, String> colLogin;
    @FXML private TableColumn<Personnel, String> colFonction;

    private ObservableList<Personnel> personnelList = FXCollections.observableArrayList();
    private PersonnelDAO personnelDAO = new PersonnelDAO();

    @FXML
    public void initialize() {
        colCin.setCellValueFactory(new PropertyValueFactory<>("cin"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colLogin.setCellValueFactory(new PropertyValueFactory<>("login"));
        colFonction.setCellValueFactory(new PropertyValueFactory<>("fonction"));

        personnelList.setAll(PersonnelDAO.getAllPersonnel());
        tableView.setItems(personnelList);

        // Remplir les champs au clic sur une ligne
        tableView.setOnMouseClicked(event -> {
            Personnel selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                cinField.setText(selected.getCin());
                nomField.setText(selected.getNom());
                prenomField.setText(selected.getPrenom());
                loginField.setText(selected.getLogin());
                fonctionField.setText(selected.getFonction());
                passwordField.setText(selected.getPassword());
            }
        });
    }

    @FXML
    private void handleAjouter() {
        String cin = cinField.getText();
        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String login = loginField.getText();
        String fonction = fonctionField.getText();
        String password = passwordField.getText();

        if (cin.isEmpty() || nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || fonction.isEmpty() || password.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Tous les champs doivent être remplis !").showAndWait();
            return;
        }

        Personnel newPersonnel = new Personnel(cin, nom, prenom, login, fonction, password);
        boolean isInserted = personnelDAO.addPersonnel(newPersonnel);

        if (isInserted) {
            personnelList.add(newPersonnel);
            new Alert(Alert.AlertType.INFORMATION, "Le personnel a été ajouté avec succès !").showAndWait();

            cinField.clear();
            nomField.clear();
            prenomField.clear();
            loginField.clear();
            fonctionField.clear();
            passwordField.clear();
        } else {
            new Alert(Alert.AlertType.ERROR, "Erreur lors de l'ajout du personnel.").showAndWait();
        }
    }

    // ✅ MÉTHODE MODIFIER
    @FXML
    private void handleModifier() {
        Personnel selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.ERROR, "Veuillez sélectionner un personnel à modifier.").showAndWait();
            return;
        }

        String cin = cinField.getText();
        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String login = loginField.getText();
        String fonction = fonctionField.getText();
        String password = passwordField.getText();

        if (cin.isEmpty() || nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || fonction.isEmpty() || password.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Tous les champs doivent être remplis !").showAndWait();
            return;
        }

        Personnel updated = new Personnel(cin, nom, prenom, login, fonction, password);
        boolean isUpdated = personnelDAO.updatePersonnel(updated);

        if (isUpdated) {
            int index = personnelList.indexOf(selected);
            personnelList.set(index, updated);
            new Alert(Alert.AlertType.INFORMATION, "Modification réussie !").showAndWait();

            cinField.clear();
            nomField.clear();
            prenomField.clear();
            loginField.clear();
            fonctionField.clear();
            passwordField.clear();
        } else {
            new Alert(Alert.AlertType.ERROR, "Erreur lors de la modification.").showAndWait();
        }
    }

    @FXML
    private void handleSupprimer() {
        Personnel selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.ERROR, "Veuillez sélectionner un personnel à supprimer.").showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment supprimer ce personnel ?", ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Confirmation de suppression");

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                boolean isDeleted = personnelDAO.deletePersonnel(selected.getCin());

                if (isDeleted) {
                    personnelList.remove(selected);
                    new Alert(Alert.AlertType.INFORMATION, "Personnel supprimé avec succès !").showAndWait();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Erreur lors de la suppression du personnel.").showAndWait();
                }
            }
        });
    }



    @FXML
    private void handleRetourAction() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projet/gestionPatient.fxml"));
            Stage stage = (Stage) cinField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion des Patients");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage()).showAndWait();
        }
    }
}
