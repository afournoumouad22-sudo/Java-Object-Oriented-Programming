import java.io.Serializable;

public abstract class Vehicules implements GestionCarburant, Serializable {
    private static final long serialVersionUID = 1L;

    protected String marque = "";
    protected String typeCarburant = "";
    protected double reservoir;
    protected double niveau;
    protected double prix;
    protected double consommation;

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
        if (niveau + quantite <= reservoir) {
            niveau += quantite;
            return quantite;
        }
        double ajoute = reservoir - niveau;
        niveau = reservoir;
        return ajoute;
    }

    @Override
    public void plein() {
        niveau = reservoir;
    }
}
