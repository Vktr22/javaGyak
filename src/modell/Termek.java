package modell;

public class Termek {

    private String nev;
    private int ar;

    // Normál konstruktor (későbbi bővítéshez, teszteléshez)
    public Termek(String nev, int ar) {
        this.nev = nev;
        this.ar = ar;
    }

    // Fájlból beolvasáshoz: egy sor feldolgozása
    public Termek(String sor) {
        // Példa sor: X;120
        String[] adatok = sor.split(";");
        this.nev = adatok[0].trim();
        this.ar = Integer.parseInt(adatok[1].trim());
    }

    public String getNev() {
        return nev;
    }

    public int getAr() {
        return ar;
    }
    
    /*
    @Override
    public String toString() {
        return super.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    */

    @Override
    public String toString() {
        return "Termek{" +
                "nev='" + nev + '\'' +
                ", ar=" + ar +
                '}';
    }
}