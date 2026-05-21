package modell;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TermekKezelo {

    private List<Termek> termekek;

    public TermekKezelo() {
        termekek = new ArrayList<>();
        beolvas();
    }

    private void beolvas() {
        try {
            List<String> sorok = Files.readAllLines(Path.of("termekek.txt"));

            // fejléc kihagyása
            for (int i = 1; i < sorok.size(); i++) {
                termekek.add(new Termek(sorok.get(i)));
            }

        } catch (IOException e) {
            throw new RuntimeException("Nem sikerült beolvasni a termekek.txt fájlt", e);
        }
    }

    public List<Termek> getTermekek() {
        return termekek;
    }
    
    //uzleti logika-statisztikak-----------------------------
    //legdragabb termek ara (linearis kereses)
    public int legdragabbAr(){
        int max = termekek.get(0).getAr();
        for (Termek t : termekek) {
            if(t.getAr()>max){
                max=t.getAr();
            }
        }
        return max;
    }
    
    //legolcsobb termek ara
    public int legolcsobbAr(){
        int min = termekek.get(0).getAr();
        for (Termek t : termekek) {
            if(t.getAr()<min){
                min = t.getAr();
            }
        }
        return min;
    }
    
    //kulonbozo termeknevek (Set)
    //itt meg nem rendezunk, az majd a nezet dolga lesz (TreeSet)
    public Set<String> termekNevek(){
        Set<String> nevek = new HashSet<>();
        for (Termek t : termekek) {
            nevek.add(t.getNev());
        }
        return nevek;
    }
    //atlagar termekenkent (Map)
    public Map<String, Double> atlagArak(){
        Map<String, Integer> osszeg = new HashMap<>();
        Map<String, Integer> darab = new HashMap<>();
        for (Termek t : termekek) {
            String nev =t.getNev();
            osszeg.put(nev, osszeg.getOrDefault(nev, 0)+t.getAr());
            darab.put(nev, darab.getOrDefault(nev, 0)+1);
        }
        Map<String, Double> atlag = new HashMap<>();
        for (String nev: osszeg.keySet()) {
            atlag.put(nev, osszeg.get(nev)/(double) darab.get(nev));
        }
        return atlag;
    }
}