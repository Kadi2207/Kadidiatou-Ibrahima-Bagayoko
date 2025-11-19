package com.kadi.tp;

public class Notation {

    private double coef;
    private double note;

    public Notation(double coef, double note) {
        if (coef < 0) {
            throw new IllegalArgumentException("Coefficient doit être >= 0");
        }
        if (note < 0 || note > 20) {
            throw new IllegalArgumentException("Note doit être entre 0 et 20");
        }
        this.coef = coef;
        this.note = note;
    }

    public double getCoef() {
        return coef;
    }

    public double getNote() {
        return note;
    }

    public void afficher() {
        System.out.printf("  - Note : %.2f  (coef : %.2f)%n", note, coef);
    }

    @Override
    public String toString() {
        return String.format("%.2f (coef %.2f)", note, coef);
    }
}
