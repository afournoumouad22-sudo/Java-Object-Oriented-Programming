package ex1;

import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SaisieAvecDelai {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r);
            t.setDaemon(true);
            return t;
        });
        Callable<String> saisie = () -> new Scanner(System.in).nextLine();
        Future<String> futur = executor.submit(saisie);
        System.out.print("Entrez votre nom (5 secondes) : ");
        try {
            String nom = futur.get(5, TimeUnit.SECONDS);
            System.out.println("Bienvenue " + nom + " !");
        } catch (TimeoutException e) {
            System.out.println("Temps écoulé : saisie annulée.");
            futur.cancel(true);
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Erreur : " + e.getMessage());
        } finally {
            executor.shutdown();
        }
    }
}
