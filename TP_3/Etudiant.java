package TP_3;


import java.util.ArrayList;

public class Etudiant {
    private int matricule;
    private String nom;
    private ArrayList<Double> notes = new ArrayList<>();

    public Etudiant(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
    }

    public int getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public void addNote(double note) {
        notes.add(note);
    }

    public double calculerMoyenne() {
        double sum = 0;
        for (double n : notes) {
            sum += n;
        }
        return notes.isEmpty() ? 0 : sum / notes.size();
    }

    @Override
    public String toString() {
        return matricule + " " + nom + " " + calculerMoyenne();
    }
}
