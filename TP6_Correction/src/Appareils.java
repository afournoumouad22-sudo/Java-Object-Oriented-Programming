import java.io.Serializable;

public abstract class Appareils implements GestionCarburant, Serializable {
    private static final long serialVersionUID = 1L;

    protected String marque = "";
    protected String typeCarburant = "";
    protected double niveau;
    protected double reservoir;
    protected boolean rechargeable;

    @Override
    public double jauge() {
        return niveau;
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
