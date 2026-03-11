package dao;

import model.Personnel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonnelDAO {

    // Méthode pour ajouter un personnel dans la base de données
    public boolean addPersonnel(Personnel personnel) {
        String sql = "INSERT INTO personnel (cin, nom, prenom, login, password, fonction) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = connexion.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            // Paramétrer la requête
            stmt.setString(1, personnel.getCin());
            stmt.setString(2, personnel.getNom());
            stmt.setString(3, personnel.getPrenom());
            stmt.setString(4, personnel.getLogin());
            stmt.setString(5, personnel.getPassword());
            stmt.setString(6, personnel.getFonction());

            // Exécuter la requête
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<Personnel> getAllPersonnel() {
        List<Personnel> list = new ArrayList<>();
        String sql = "SELECT cin, nom, prenom, login, password, fonction FROM personnel";

        try (Connection conn = connexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Personnel p = new Personnel(
                        rs.getString("cin"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("fonction")
                );
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean updatePersonnel(Personnel personnel) {
        String sql = "UPDATE personnel SET nom = ?, prenom = ?, login = ?, fonction = ?, password = ? WHERE cin = ?";

        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, personnel.getNom());
            stmt.setString(2, personnel.getPrenom());
            stmt.setString(3, personnel.getLogin());
            stmt.setString(4, personnel.getFonction());
            stmt.setString(5, personnel.getPassword());
            stmt.setString(6, personnel.getCin());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean deletePersonnel(String cin) {
        String sql = "DELETE FROM personnel WHERE cin = ?";

        try (Connection conn = connexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cin);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



}
