package TP_3;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Annuaire {
    private HashMap<String, Contact> contacts = new HashMap<>();

    public void ajouter(Contact c) {
        contacts.put(c.getNom(), c);
    }

    public Contact rechercher(String nom) {
        return contacts.get(nom);
    }

    public void supprimer(String nom) {
        contacts.remove(nom);
    }

    public void afficherTrie() {
        TreeMap<String, Contact> treeMap = new TreeMap<>(contacts);
        for (Contact c : treeMap.values()) {
            System.out.println(c);
        }
    }

    public static void main(String[] args) {
        Annuaire a = new Annuaire();
        a.ajouter(new Contact("Ali", "111"));
        a.ajouter(new Contact("Sara", "222"));
        a.ajouter(new Contact("Omar", "333"));
        a.ajouter(new Contact("Nina", "444"));
        a.ajouter(new Contact("Yassine", "555"));

        System.out.println(a.rechercher("Sara"));
        a.afficherTrie();
        a.supprimer("Omar");
        a.afficherTrie();
    }
}
