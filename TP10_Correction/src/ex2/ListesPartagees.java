package ex2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class ListesPartagees {
    public static void main(String[] args) throws InterruptedException {
        remplir("ArrayList", new ArrayList<>());
        remplir("Vector", new Vector<>());
        remplir("ArrayList synchronisée", Collections.synchronizedList(new ArrayList<>()));
    }

    static void remplir(String nom, List<Integer> liste) throws InterruptedException {
        Runnable ajout = () -> {
            for (int i = 0; i < 1000; i++) {
                liste.add(i);
            }
        };
        Thread t1 = new Thread(ajout);
        Thread t2 = new Thread(ajout);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(nom + " : " + liste.size());
    }
}
