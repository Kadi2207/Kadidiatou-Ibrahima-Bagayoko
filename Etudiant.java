package com.kadi.tp;

public class Etudiant {
    private String nom;
    private double moyenne;
    private String avis;
    private Notation[] notes; // tableau d’objets Notation

    public Etudiant(String nom, Notation[] notes) {
        this.nom = nom;
        this.notes = notes;
    }
    public double getMoyenne() {
        return moyenne;
    }

    public String getAvis() {
        return avis;
    }

    public void moyenne() {
        double sommeNotes = 0;
        double sommeCoef = 0;

        for (int i = 0; i < notes.length; i++) {
            sommeNotes += notes[i].getNote() * notes[i].getCoef();
            sommeCoef += notes[i].getCoef();
        }

        moyenne = sommeNotes / sommeCoef;
    }
    public void avis() {
        if (moyenne >= 10) {
            avis = "Admis";
        } else {
            avis = "Ajourné";
        }
    }
    public void afficher() {
        moyenne(); // calcul automatique
        avis();    // avis automatique

        System.out.println("Nom : " + nom);
        System.out.println("Notes : ");
        for (int i = 0; i < notes.length; i++) {
            notes[i].afficher();
        }
        System.out.println("Moyenne : " + moyenne);
        System.out.println("Avis : " + avis);
    }

}
