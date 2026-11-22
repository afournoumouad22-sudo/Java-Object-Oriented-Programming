package TP05.Ex2;

public abstract class Appareils implements GestionCarburant {
    protected String marque;
    protected String typeCarburant;   // piles, piles rechargeables, batteries
    protected double niveau;          // en pourcentage
    protected boolean rechargeable;

    public Appareils(String marque, String typeCarburant,
                     double niveau, boolean rechargeable) {
        this.marque = marque;
        this.typeCarburant = typeCarburant;
        this.niveau = niveau;
        this.rechargeable = rechargeable;
    }

    @Override
    public double jauge() {
        return niveau;
    }

    @Override
    public double remplir(double quantite) {
        if (!rechargeable) {
            System.out.println("Cet appareil n'est pas rechargeable !");
            return 0;
        }
        double libre = 100 - niveau;
        if (quantite <= libre) {
            niveau += quantite;
            return quantite;
        }
        niveau = 100;
        return libre;
    }

    @Override
    public void plein() {
        if (!rechargeable) {
            System.out.println("Cet appareil n'est pas rechargeable !");
            return;
        }
        niveau = 100;
    }
}
