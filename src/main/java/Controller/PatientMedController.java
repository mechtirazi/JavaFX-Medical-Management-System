package Controller;

import dao.PatientMedDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Patient;
import model.PatientMed;

public class PatientMedController {

    @FXML private TableView<PatientMed> tablePM;
    @FXML private TableColumn<PatientMed, String> refMedColumn;
    @FXML private TableColumn<PatientMed, String> cinPatColumn;
    @FXML private TextField refMedInput;
    @FXML private TextField cinPatInput;
    @FXML private ComboBox<Integer> refMedComboBox;
    @FXML private ComboBox<String> cinPatComboBox;

    private ObservableList<PatientMed> data = FXCollections.observableArrayList();

    /*@FXML
    public void initialize() {
        refMedColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRefMed()));
        cinPatColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCinPat()));

        data.addAll(PatientMedDAO.getAll());
        tablePM.setItems(data);
    }*/
    @FXML
    public void initialize() {
        refMedColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRefMed()));
        cinPatColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCinPat()));

        data.addAll(PatientMedDAO.getAll());
        tablePM.setItems(data);

        // 👇 Chargement des valeurs dans les ComboBox
        refMedComboBox.setItems(FXCollections.observableArrayList(PatientMedDAO.getAllRefMeds()));
        cinPatComboBox.setItems(FXCollections.observableArrayList(PatientMedDAO.getAllCinPats()));
    }


   /* @FXML
    public void handleAjouter() {
        String refMed = refMedInput.getText();
        String cinPat = cinPatInput.getText();

        if (refMed.isEmpty() || cinPat.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Veuillez remplir tous les champs").showAndWait();
            return;
        }

        // Vérification si patient et médicament existent
        if (!PatientMedDAO.patientExists(cinPat)) {
            new Alert(Alert.AlertType.ERROR, "CIN du patient n'existe pas !").showAndWait();
            return;
        }

        if (!PatientMedDAO.medicamentExists(refMed)) {
            new Alert(Alert.AlertType.ERROR, "Référence du médicament n'existe pas !").showAndWait();
            return;
        }

        // Si tout est OK, on insère
        PatientMed pm = new PatientMed(refMed, cinPat);
        PatientMedDAO.insert(pm);
        data.add(pm);

        refMedInput.clear();
        cinPatInput.clear();
    }*/
    @FXML
    private void handleGoToPersonnel() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/personnelle.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) tablePM.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Gestion du Personnel");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage());
            alert.showAndWait();
        }
    }
    @FXML
    public void handleAjouter() {
        Integer refMed = refMedComboBox.getValue();
        String cinPat = cinPatComboBox.getValue();

        if (refMed == null || cinPat == null) {
            new Alert(Alert.AlertType.ERROR, "Veuillez sélectionner un médicament et un patient.").showAndWait();
            return;
        }

        if (!PatientMedDAO.patientExists(cinPat)) {
            new Alert(Alert.AlertType.ERROR, "CIN du patient n'existe pas !").showAndWait();
            return;
        }

        if (!PatientMedDAO.medicamentExists(String.valueOf(refMed))) {
            new Alert(Alert.AlertType.ERROR, "Référence du médicament n'existe pas !").showAndWait();
            return;
        }

        PatientMed pm = new PatientMed(String.valueOf(refMed), cinPat);
        PatientMedDAO.insert(pm);
        data.add(pm);

        refMedComboBox.setValue(null);
        cinPatComboBox.setValue(null);
    }
    @FXML
    private void handleRetourAction() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projet/gestionPatient.fxml"));
            Stage stage = (Stage) tablePM.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion des Patients");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void handlemodif() {
        PatientMed selectedPM = tablePM.getSelectionModel().getSelectedItem();

        if (selectedPM == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une relation à modifier.").showAndWait();
            return;
        }

        Integer newRefMed = refMedComboBox.getValue();
        String newCinPat = cinPatComboBox.getValue();

        if (newRefMed == null || newCinPat == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un médicament et un patient.").showAndWait();
            return;
        }

        // Optionnel : confirmation avant modification
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Confirmer la modification ?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        PatientMed updatedPM = new PatientMed(String.valueOf(newRefMed), newCinPat);

        try {
            PatientMedDAO.update(selectedPM, updatedPM);

            // Mise à jour locale
            selectedPM.setRefMed(String.valueOf(newRefMed));
            selectedPM.setCinPat(newCinPat);
            tablePM.refresh();

            new Alert(Alert.AlertType.INFORMATION, "Relation modifiée avec succès !").showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors de la modification : " + e.getMessage()).showAndWait();
        }
    }
    @FXML
    private void handlesupprimer() {
        PatientMed selectedPM = tablePM.getSelectionModel().getSelectedItem();

        if (selectedPM == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une relation à supprimer.").showAndWait();
            return;
        }

        // Confirmation avant suppression
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Confirmez-vous la suppression de cette relation ?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        try {
            // Suppression dans la base via DAO (à implémenter)
            PatientMedDAO.delete(selectedPM);

            // Suppression locale dans la liste observable
            data.remove(selectedPM);

            new Alert(Alert.AlertType.INFORMATION, "Relation supprimée avec succès !").showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors de la suppression : " + e.getMessage()).showAndWait();
        }
    }






}
