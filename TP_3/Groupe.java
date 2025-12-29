package TP_3;

import java.util.HashMap;

public class Groupe {
    private String nom;
    private HashMap<Integer, Etudiant> etudiants = new HashMap<>();

    public Groupe(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void ajouter(Etudiant e) {
        etudiants.put(e.getMatricule(), e);
    }

    public Etudiant rechercher(int matricule) {
        return etudiants.get(matricule);
    }

    public void supprimer(int matricule) {
        etudiants.remove(matricule);
    }

    public int taille() {
        return etudiants.size();
    }

    public double moyenneGroupe() {
        double sum = 0;
        for (Etudiant e : etudiants.values()) {
            sum += e.calculerMoyenne();
        }
        return etudiants.isEmpty() ? 0 : sum / etudiants.size();
    }

    public HashMap<Integer, Etudiant> getEtudiants() {
        return etudiants;
    }
}
