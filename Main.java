package com.kadi.tp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/test_jdbc?createDatabaseIfNotExist=true";
        String username = "root";
        String password = "root";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database successfully");

            String sql = "SELECT * FROM etudiants";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet data = stmt.executeQuery();

            while (data.next()) {
                String name = data.getString("name");      // ou "nom" selon ta table
                String avis = data.getString("avis");
                float moyenne = data.getFloat("moyenne");

                System.out.println(String.format("Name: %s, Moyenne: %.2f, Avis: %s",
                        name, moyenne, avis));
            }

            data.close();
            stmt.close();

            String sqlNotes = "SELECT etudiant_id, coef, note FROM notations";
            PreparedStatement stmtNotes = conn.prepareStatement(sqlNotes);
            ResultSet notesData = stmtNotes.executeQuery();

            System.out.println("\n--- NOTATIONS ---");

            while (notesData.next()) {
                int etudiantId = notesData.getInt("etudiant_id");
                double coef = notesData.getDouble("coef");
                double note = notesData.getDouble("note");

                System.out.println(String.format("Etudiant ID: %d | Note: %.2f | Coef: %.2f",
                        etudiantId, note, coef));
            }

            notesData.close();
            stmtNotes.close();

            Map<Integer, List<Notation>> mapNotes = new HashMap<>();

            String sqlNot = "SELECT * FROM notations";
            PreparedStatement stmtNot = conn.prepareStatement(sqlNot);
            ResultSet rsNot = stmtNot.executeQuery();

            while (rsNot.next()) {
                int etuId = rsNot.getInt("etudiant_id");
                double note = rsNot.getDouble("note");
                double coef = rsNot.getDouble("coef");

                Notation n = new Notation(coef, note);

                mapNotes.putIfAbsent(etuId, new ArrayList<>());

                mapNotes.get(etuId).add(n);
            }

            rsNot.close();
            stmtNot.close();

            System.out.println("\n--- OBJETS ETUDIANTS ---");

            String sqlE = "SELECT * FROM etudiants";
            PreparedStatement stmtE = conn.prepareStatement(sqlE);
            ResultSet rsE = stmtE.executeQuery();

            while (rsE.next()) {
                int id = rsE.getInt("id");
                String nom = rsE.getString("name");

                List<Notation> notes = mapNotes.getOrDefault(id, new ArrayList<>());

                Notation[] tabNotes = notes.toArray(new Notation[0]);

                Etudiant etu = new Etudiant(nom, tabNotes);

                etu.moyenne();
                etu.avis();

                etu.afficher();
            }

            rsE.close();
            stmtE.close();

            Notation[] mesNotes = {
                    new Notation(3, 16),  // coef 3, note 16
                    new Notation(2, 14)   // coef 2, note 14
            };

            ajouterEtudiant(conn, "Mohamed", mesNotes);

            System.out.println("Nouvel étudiant ajouté avec ses notes !");

            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void ajouterEtudiant(Connection conn, String nom, Notation[] notes) throws SQLException {
        String sqlEtu = "INSERT INTO etudiants (name, moyenne, avis) VALUES (?, 0, NULL)";
        PreparedStatement stmtEtu = conn.prepareStatement(sqlEtu, PreparedStatement.RETURN_GENERATED_KEYS);
        stmtEtu.setString(1, nom);
        stmtEtu.executeUpdate();

        ResultSet rs = stmtEtu.getGeneratedKeys();
        int etuId = 0;
        if (rs.next()) {
            etuId = rs.getInt(1);
        }
        rs.close();
        stmtEtu.close();

        String sqlNote = "INSERT INTO notations (etudiant_id, note, coef) VALUES (?, ?, ?)";
        PreparedStatement stmtNote = conn.prepareStatement(sqlNote);
        for (Notation n : notes) {
            stmtNote.setInt(1, etuId);
            stmtNote.setDouble(2, n.getNote());
            stmtNote.setDouble(3, n.getCoef());
            stmtNote.executeUpdate();
        }
        stmtNote.close();
    }
}
