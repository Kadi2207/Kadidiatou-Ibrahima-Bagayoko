package com.kadi.tp;

public class TestNotation {
    public static void main(String[] args) {
        Notation n1 = new Notation(2, 15.5);

        n1.afficher();

        System.out.println("Note seule : " + n1.getNote());
        System.out.println("Coefficient seul : " + n1.getCoef());
    }
}
