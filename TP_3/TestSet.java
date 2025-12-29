package TP_3;


import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class TestSet {
    public static void main(String[] args) {
        Set<Personne> hashSet = new HashSet<>();
        Set<Personne> treeSet = new TreeSet<>();

        Personne p1 = new Personne("Ali", 25);
        Personne p2 = new Personne("Sara", 20);
        Personne p3 = new Personne("Omar", 30);
        Personne p4 = new Personne("Nina", 22);
        Personne p5 = new Personne("Ali", 25);

        hashSet.add(p1);
        hashSet.add(p2);
        hashSet.add(p3);
        hashSet.add(p4);
        hashSet.add(p5);

        treeSet.addAll(hashSet);

        System.out.println(hashSet);
        System.out.println(treeSet);

        Set<Personne> treeSetNomDesc = new TreeSet<>(Comparator.comparing(Personne::getNom).reversed());
        treeSetNomDesc.addAll(hashSet);
        System.out.println(treeSetNomDesc);
    }
}
