package TP_3;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.TreeMap;

public class TestCollections {
    public static void main(String[] args) {
        LinkedList<Etudiant> list = new LinkedList<>();

        Etudiant e1 = new Etudiant(1, "Ali");
        e1.addNote(12);
        e1.addNote(14);

        Etudiant e2 = new Etudiant(2, "Sara");
        e2.addNote(15);
        e2.addNote(16);

        Etudiant e3 = new Etudiant(3, "Omar");
        e3.addNote(10);
        e3.addNote(11);

        Etudiant e4 = new Etudiant(4, "Nina");
        e4.addNote(18);
        e4.addNote(17);

        Etudiant e5 = new Etudiant(5, "Yassine");
        e5.addNote(9);
        e5.addNote(10);

        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.add(e5);

        Set<Etudiant> set = new HashSet<>(list);
        System.out.println(set);

        TreeMap<Integer, Etudiant> treeMap = new TreeMap<>();
        for (Etudiant e : list) {
            treeMap.put(e.getMatricule(), e);
        }

        for (Etudiant e : treeMap.values()) {
            System.out.println(e);
        }
    }
}

