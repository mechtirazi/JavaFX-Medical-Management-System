package dao;

import model.Medicament;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicamentDAO {

    public static List<Medicament> getAllMedicaments() {
        List<Medicament> list = new ArrayList<>();
        try {
            Connection conn =connexion.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM medicament");
            while (rs.next()) {
                Medicament m = new Medicament(
                        rs.getString("ref"),
                        rs.getString("libelle"),
                        rs.getDouble("prix")
                );
                list.add(m);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addMedicament(Medicament medicament) {
        String sql = "INSERT INTO medicament (ref, libelle, prix) VALUES (?, ?, ?)";

        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, medicament.getRef());
            stmt.setString(2, medicament.getLibelle());
            stmt.setDouble(3, medicament.getPrix());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'ajout du médicament : " + e.getMessage());
        }
    }
    public static void deleteMedicament(String ref) {
        try (Connection conn = connexion.getConnection()) {
            String sql = "DELETE FROM medicament WHERE ref = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, ref);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateMedicament(Medicament medicament) {
        try (Connection conn = connexion.getConnection()) {
            String sql = "UPDATE medicament SET libelle = ?, prix = ? WHERE ref = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, medicament.getLibelle());
            stmt.setDouble(2, medicament.getPrix());
            stmt.setString(3, medicament.getRef());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



}
