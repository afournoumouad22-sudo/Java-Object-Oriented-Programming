package ex3;

public class CompteBancaire {
    private double solde;

    public CompteBancaire(double soldeInitial) {
        this.solde = soldeInitial;
    }

    public synchronized void deposer(double montant) {
        solde += montant;
        notifyAll();
    }

    public synchronized void retirer(double montant) throws InterruptedException {
        while (solde < montant) {
            wait();
        }
        solde -= montant;
    }

    public synchronized double getSolde() {
        return solde;
    }
}
