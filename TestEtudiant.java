package com.kadi.tp;

public class TestEtudiant {
    public static void main(String[] args) {

        Notation n1 = new Notation(2, 12);
        Notation n2 = new Notation(3, 15);
        Notation n3 = new Notation(1, 8);

        Notation[] tabNotes = { n1, n2, n3 };

        Etudiant e1 = new Etudiant("Amine", tabNotes);

        e1.moyenne();
        e1.avis();

        e1.afficher();
    }
}
