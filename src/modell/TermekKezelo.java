package modell;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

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
}