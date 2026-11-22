package TP05.Ex2;

public class Vehicules implements GestionCarburant {
    protected String marque;
    protected String typeCarburant;
    protected double reservoir;
    protected double niveau;
    protected double prix;
    protected double consommation;

    public Vehicules(String marque, String typeCarburant, double reservoir,
                     double niveau, double prix, double consommation) {
        this.marque = marque;
        this.typeCarburant = typeCarburant;
        this.reservoir = reservoir;
        this.niveau = niveau;
        this.prix = prix;
        this.consommation = consommation;
    }

    @Override
    public double jauge() {
        return niveau;
    }

    @Override
    public void consommer() {
        niveau = Math.max(0, niveau - consommation);
    }

    @Override
    public double remplir(double quantite) {
        double libre = reservoir - niveau;
        if (quantite <= libre) {
            niveau += quantite;
            return quantite;
        }
        niveau = reservoir;
        return libre;
    }

    @Override
    public void plein() {
        niveau = reservoir;
    }
}