package ex3;

import java.util.ArrayList;
import java.util.List;

public class Banque {
    private static final int NB_DEPOTS = 3;
    private static final int NB_RETRAITS = 2;
    private static final int FOIS = 10;
    private static final double MONTANT_DEPOT = 100.0;
    private static final double MONTANT_RETRAIT = 50.0;

    public static void main(String[] args) throws InterruptedException {
        CompteBancaire compte = new CompteBancaire(0);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < NB_DEPOTS; i++) {
            threads.add(new Thread(() -> {
                for (int j = 0; j < FOIS; j++) {
                    compte.deposer(MONTANT_DEPOT);
                }
            }));
        }
        for (int i = 0; i < NB_RETRAITS; i++) {
            threads.add(new Thread(() -> {
                for (int j = 0; j < FOIS; j++) {
                    try {
                        compte.retirer(MONTANT_RETRAIT);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }));
        }

        threads.forEach(Thread::start);
        for (Thread t : threads) {
            t.join();
        }

        double attendu = NB_DEPOTS * FOIS * MONTANT_DEPOT - NB_RETRAITS * FOIS * MONTANT_RETRAIT;
        System.out.println("Solde attendu : " + attendu);
        System.out.println("Solde final   : " + compte.getSolde());
    }
}
