
package app;

import modell.TermekKezelo;
import modell.Termek;


public class Program {

    
    public static void main(String[] args) {
        TermekKezelo tk = new TermekKezelo();
        System.out.println("Legdrágább: " + tk.legdragabbAr());
        System.out.println("Legolcsóbb: " + tk.legolcsobbAr());
        System.out.println("Terméknevek: " + tk.termekNevek());
        System.out.println("Átlagárak: " + tk.atlagArak());
    }
}