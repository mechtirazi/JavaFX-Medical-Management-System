package dao;

import model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    public static void ajouterPatient(Patient patient) throws SQLException {
        String sql = "INSERT INTO patient (cin, nom, prenom, sexe, tel) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getCin());
            stmt.setString(2, patient.getNom());
            stmt.setString(3, patient.getPrenom());
            stmt.setString(4, patient.getSexe());
            stmt.setString(5, patient.getTel());
            stmt.executeUpdate();
        }
    }

    public static List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient";
        try (Connection conn = connexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getString("cin"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("tel")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void supprimerPatient(Patient patient) throws Exception {
        // SQL query to delete the patient by CIN or ID
        String query = "DELETE FROM patient WHERE cin = ?";

        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, patient.getCin());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la suppression du patient", e);
        }
    }

    public static void modifierPatient(Patient patient) throws Exception {
        String query = "UPDATE patient SET nom = ?, prenom = ?, sexe = ?, tel = ? WHERE cin = ?";

        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, patient.getNom());
            stmt.setString(2, patient.getPrenom());
            stmt.setString(3, patient.getSexe());
            stmt.setString(4, patient.getTel());
            stmt.setString(5, patient.getCin());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la modification du patient", e);
        }
    }

}
