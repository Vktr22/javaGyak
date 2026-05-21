
package app;

import modell.Termek;


public class Program {

    
    public static void main(String[] args) {
        
        Termek t1 = new Termek("X", 120);
        Termek t2 = new Termek("Y;80");

        System.out.println(t1);
        System.out.println(t2);

    }
    
}
