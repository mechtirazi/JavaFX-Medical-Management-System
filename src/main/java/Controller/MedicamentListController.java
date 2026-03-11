package Controller;

import dao.MedicamentDAO;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Medicament;

import java.awt.event.ActionEvent;
import java.util.Optional;

public class MedicamentListController {
    @FXML private TableView<Medicament> tableMedicament;
    @FXML private TableColumn<Medicament, String> refColumn;
    @FXML
    private TableColumn<Medicament, String> libelleColumn;
    @FXML private TableColumn<Medicament, Number> prixColumn;
    @FXML
    private Button ajouterButton;
    private ObservableList<Medicament> medicaments = FXCollections.observableArrayList();
    @FXML private Button suivantButton;
    @FXML
    public void initialize() {
        refColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRef()));
        libelleColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLibelle()));
        prixColumn.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPrix()));

        medicaments.addAll(MedicamentDAO.getAllMedicaments());
        tableMedicament.setItems(medicaments);
    }
    @FXML
    private void handleAjouterAction() {
        // Saisie de la référence
        TextInputDialog refDialog = new TextInputDialog();
        refDialog.setTitle("Ajout Médicament");
        refDialog.setHeaderText(null);
        refDialog.setContentText("Référence :");
        String ref = refDialog.showAndWait().orElse(null);
        if (ref == null || ref.isEmpty()) return;

        // Saisie du libellé
        TextInputDialog libelleDialog = new TextInputDialog();
        libelleDialog.setTitle("Ajout Médicament");
        libelleDialog.setHeaderText(null);
        libelleDialog.setContentText("Libellé :");
        String libelle = libelleDialog.showAndWait().orElse(null);
        if (libelle == null || libelle.isEmpty()) return;

        // Saisie du prix
        TextInputDialog prixDialog = new TextInputDialog();
        prixDialog.setTitle("Ajout Médicament");
        prixDialog.setHeaderText(null);
        prixDialog.setContentText("Prix :");
        String prixStr = prixDialog.showAndWait().orElse(null);
        if (prixStr == null || prixStr.isEmpty()) return;

        try {
            double prix = Double.parseDouble(prixStr);
            Medicament medicament = new Medicament(ref, libelle, prix);

            // Insertion dans la base
            MedicamentDAO.addMedicament(medicament);

            // Mise à jour de la TableView
            medicaments.add(medicament);

            // Confirmation
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Ajout Réussi");
            alert.setHeaderText(null);
            alert.setContentText("Le médicament a été ajouté avec succès !");
            alert.showAndWait();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Le prix doit être un nombre valide !");
            alert.showAndWait();
        }
    }
    @FXML
    private void handleSupprimerAction() {
        Medicament selected = tableMedicament.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucun médicament sélectionné");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez sélectionner un médicament à supprimer.");
            alert.showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation de suppression");
        confirm.setHeaderText(null);
        confirm.setContentText("Voulez-vous vraiment supprimer ce médicament ?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Supprimer de la base
            MedicamentDAO.deleteMedicament(selected.getRef());

            // Supprimer de la table
            medicaments.remove(selected);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Suppression");
            alert.setHeaderText(null);
            alert.setContentText("Le médicament a été supprimé avec succès !");
            alert.showAndWait();
        }
    }
    @FXML
    private void handleModifierAction() {
        Medicament selected = tableMedicament.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucun médicament sélectionné");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez sélectionner un médicament à modifier.");
            alert.showAndWait();
            return;
        }

        TextInputDialog dialogLibelle = new TextInputDialog(selected.getLibelle());
        dialogLibelle.setTitle("Modifier Libellé");
        dialogLibelle.setHeaderText(null);
        dialogLibelle.setContentText("Nouveau libellé :");
        Optional<String> newLibelle = dialogLibelle.showAndWait();

        if (newLibelle.isEmpty()) return;

        TextInputDialog dialogPrix = new TextInputDialog(String.valueOf(selected.getPrix()));
        dialogPrix.setTitle("Modifier Prix");
        dialogPrix.setHeaderText(null);
        dialogPrix.setContentText("Nouveau prix :");
        Optional<String> newPrixStr = dialogPrix.showAndWait();

        if (newPrixStr.isEmpty()) return;

        try {
            double newPrix = Double.parseDouble(newPrixStr.get());

            selected.setLibelle(newLibelle.get());
            selected.setPrix(newPrix);

            // Met à jour dans la base de données
            MedicamentDAO.updateMedicament(selected);

            // Rafraîchir la table (si besoin)
            tableMedicament.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Modification réussie");
            alert.setHeaderText(null);
            alert.setContentText("Le médicament a été modifié avec succès.");
            alert.showAndWait();
        } catch (NumberFormatException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("Erreur");
            error.setHeaderText(null);
            error.setContentText("Prix invalide.");
            error.showAndWait();
        }
    }
    /*@FXML
    private void goToPatientMed() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/patientmed.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) suivantButton.getScene().getWindow();  // Utiliser le bouton pour obtenir la fenêtre actuelle
            stage.setScene(new Scene(root));
            stage.setTitle("Liste Patient-Médicament");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de l'interface Patient-Médicament").show();
        }
    }*/


    @FXML
    private void handleRetourAction() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projet/gestionPatient.fxml"));
            Stage stage = (Stage) tableMedicament.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion des Patients");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur de chargement : " + e.getMessage()).showAndWait();
        }
    }





}
