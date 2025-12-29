package TP_3;


import java.util.ArrayList;
import java.util.Collections;

public class TestList {
    public static void main(String[] args) {
        ArrayList<Personne> personnes = new ArrayList<>();
        personnes.add(new Personne("Ali", 25));
        personnes.add(new Personne("Sara", 20));
        personnes.add(new Personne("Omar", 30));
        personnes.add(new Personne("Nina", 22));
        personnes.add(new Personne("Ali", 25));

        System.out.println(personnes);
        Collections.sort(personnes);
        System.out.println(personnes);

        System.out.println(personnes.contains(new Personne("Sara", 20)));

        personnes.remove(new Personne("Ali", 25));
        System.out.println(personnes);
    }
}
