package dao;

import model.PatientMed;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static dao.connexion.getConnection;

public class PatientMedDAO {
    public static List<PatientMed> getAll() {
        List<PatientMed> list = new ArrayList<>();
        try (Connection conn = getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM patientmed");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new PatientMed(rs.getString("refMed"), rs.getString("cinPat")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insert(PatientMed pm) {
        try (Connection conn = getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO patientmed (refMed, cinPat) VALUES (?, ?)");
            stmt.setString(1, pm.getRefMed());
            stmt.setString(2, pm.getCinPat());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean patientExists(String cin) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM patient WHERE cin = ?")) {
            ps.setString(1, cin);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean medicamentExists(String refMed) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM medicament WHERE ref = ?")) {
            ps.setInt(1, Integer.parseInt(refMed));
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            return false;
        }

    }

    // Retourne tous les CIN des patients
    public static List<String> getAllCinPats() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT cin FROM patient";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("cin"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Retourne toutes les références des médicaments
    public static List<Integer> getAllRefMeds() {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT ref FROM medicament";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getInt("ref"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public static void update(PatientMed oldPM, PatientMed newPM) {
        String sql = "UPDATE patientmed SET refMed = ?, cinPat = ? WHERE refMed = ? AND cinPat = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newPM.getRefMed());
            stmt.setString(2, newPM.getCinPat());
            stmt.setString(3, oldPM.getRefMed());
            stmt.setString(4, oldPM.getCinPat());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la modification : " + e.getMessage());
        }
    }

    public static void delete(PatientMed pm) throws SQLException {
        String sql = "DELETE FROM patientmed WHERE refMed = ? AND cinPat = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pm.getRefMed());
            stmt.setString(2, pm.getCinPat());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Aucune relation supprimée, elle n'existe peut-être pas.");
            }
        }

    }}
