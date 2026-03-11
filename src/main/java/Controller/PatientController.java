package Controller;

import com.example.projet.HelloApplication;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import dao.PatientDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Patient;

import java.io.FileOutputStream;
import java.io.IOException;

public class PatientController {
    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, String> cinColumn;
    @FXML private TableColumn<Patient, String> nomColumn;
    @FXML private TableColumn<Patient, String> prenomColumn;

    @FXML private TextField cinField;
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField sexeField;
    @FXML private TextField telField;

    @FXML private Button ajouterButton;
    @FXML private Button modifierButton;
    @FXML private Button supprimerButton;
    @FXML private Button pdfButton;


    private ObservableList<Patient> patients = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cinColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCin()));
        nomColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNom()));
        prenomColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPrenom()));

        // Charger patients depuis BDD
        patients.addAll(PatientDAO.getAllPatients());
        patientTable.setItems(patients);




        // Quand on clique sur une ligne → remplir le formulaire
        patientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                cinField.setText(newVal.getCin());
                nomField.setText(newVal.getNom());
                prenomField.setText(newVal.getPrenom());
                sexeField.setText(newVal.getSexe());
                telField.setText(newVal.getTel());
            }
        });



    }



    @FXML
    private void handleAjouter() {
        String cin = cinField.getText();
        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String sexe = sexeField.getText();
        String tel = telField.getText();

        if (cin.isEmpty() || nom.isEmpty() || prenom.isEmpty() || sexe.isEmpty() || tel.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Tous les champs sont requis.").show();
            return;
        }

        Patient p = new Patient(cin, nom, prenom, sexe, tel);
        try {
            PatientDAO.ajouterPatient(p);
            patients.add(p);
            new Alert(Alert.AlertType.INFORMATION, "Patient ajouté !").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur : " + e.getMessage()).show();
        }
    }



    @FXML
    private void handleSupprimer() {
// Get the selected patient
        Patient selectedPatient = patientTable.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un patient à supprimer.").show();
            return;
        }

        // Ask for confirmation
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION,
                "Êtes-vous sûr de vouloir supprimer ce patient ?");
        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // Delete from database
                    PatientDAO.supprimerPatient(selectedPatient);

                    // Remove from the TableView
                    patients.remove(selectedPatient);
                    new Alert(Alert.AlertType.INFORMATION, "Patient supprimé !").show();
                } catch (Exception e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Erreur lors de la suppression : " + e.getMessage()).show();
                }
            }
        });
    }
    @FXML
    private void handleModifier() {
        Patient selectedPatient = patientTable.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un patient à modifier.").show();
            return;
        }

        // Récupérer les nouvelles données du formulaire
        String newCin = cinField.getText();
        String newNom = nomField.getText();
        String newPrenom = prenomField.getText();
        String newSexe = sexeField.getText();
        String newTel = telField.getText();

        // Valider les champs
        if (newCin.isEmpty() || newNom.isEmpty() || newPrenom.isEmpty() || newSexe.isEmpty() || newTel.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Tous les champs sont requis.").show();
            return;
        }

        // Créer un patient avec les nouvelles données
        selectedPatient.setCin(newCin);
        selectedPatient.setNom(newNom);
        selectedPatient.setPrenom(newPrenom);
        selectedPatient.setSexe(newSexe);
        selectedPatient.setTel(newTel);

        try {
            // Appeler PatientDAO pour mettre à jour le patient dans la base de données
            PatientDAO.modifierPatient(selectedPatient);

            // Mettre à jour la TableView
            patientTable.refresh();
            new Alert(Alert.AlertType.INFORMATION, "Patient modifié avec succès !").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur : " + e.getMessage()).show();
        }
    }

    @FXML
    private void handleExporterPDF() {
        Patient selectedPatient = patientTable.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un patient.").show();
            return;
        }

        Document document = new Document();
        try {
            String fileName = "Patient_" + selectedPatient.getCin() + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("Détails du Patient"));
            document.add(new Paragraph("---------------------------"));
            document.add(new Paragraph("CIN     : " + selectedPatient.getCin()));
            document.add(new Paragraph("Nom     : " + selectedPatient.getNom()));
            document.add(new Paragraph("Prénom  : " + selectedPatient.getPrenom()));
            document.add(new Paragraph("Sexe    : " + selectedPatient.getSexe()));
            document.add(new Paragraph("Téléphone : " + selectedPatient.getTel()));

            document.close();
            new Alert(Alert.AlertType.INFORMATION, "PDF généré : " + fileName).show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors de la génération du PDF").show();
        }}
    @FXML
    private void goToMedicament() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/medicament.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) cinField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Liste des Médicaments");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de l'interface").show();
        }
    }
    @FXML
    private void handleGoToPersonnel() {
        try {
            // 1. Charger le fichier FXML
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projet/personnelle.fxml"));

            // 2. Récupérer la scène actuelle
            Stage stage = (Stage) cinField.getScene().getWindow();

            // 3. Changer la scène
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion du Personnel");

        } catch (NullPointerException e) {
            showError("Erreur: Champ 'cinField' non initialisé ou scène introuvable");
        } catch (IOException e) {
            showError("Fichier personnelle.fxml introuvable ou invalide: " + e.getMessage());
        }
    }

    // Méthode utilitaire pour afficher les erreurs
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    private void goToPatientMed() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projet/patientmed.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) cinField.getScene().getWindow();  // Utiliser le bouton pour obtenir la fenêtre actuelle
            stage.setScene(new Scene(root));
            stage.setTitle("Liste Patient-Médicament");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de l'interface Patient-Médicament").show();
        }
    }




}
