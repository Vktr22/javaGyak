package nezet;

import modell.TermekKezelo;

import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class KonzolNezet {

    private TermekKezelo modell;

    public KonzolNezet(TermekKezelo modell) {
        this.modell = modell;
    }

    public void kiir() {
        // Legdrágább ár
        System.out.println("Legdrágább ár: " + modell.legdragabbAr());

        // Terméknevek ABC sorrendben
        System.out.print("Különböző terméknevek ABC szerint: ");
        TreeSet<String> nevek = new TreeSet<>(modell.termekNevek());
        System.out.println(nevek);

        // Átlagárak ABC sorrendben
        System.out.println("Átlagárak termékenként ABC szerint:");
        TreeMap<String, Double> atlagok = new TreeMap<>(modell.atlagArak());

        for (Map.Entry<String, Double> e : atlagok.entrySet()) {
            System.out.printf("%s: %.2f%n", e.getKey(), e.getValue());
        }
    }
}