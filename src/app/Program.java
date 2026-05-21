
package app;

import modell.TermekKezelo;
import modell.Termek;


public class Program {

    
    public static void main(String[] args) {
        TermekKezelo tk = new TermekKezelo();
        
        for (Termek t : tk.getTermekek()) {
            System.out.println(t);
        }
    }
    
}
