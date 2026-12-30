import java.util.Scanner;

public class Portable extends Appareils {
    private static final long serialVersionUID = 1L;

    private String type = "GSM";
    private boolean wap;
    private double consommation;

    public Portable() {
        typeCarburant = "batteries";
        rechargeable = true;
    }

    @Override
    public void consommer() {
        niveau = Math.max(0, niveau - consommation);
    }

    public void afficherAttributs() {
        System.out.println("Marque : " + marque);
        System.out.println("Carburant : " + typeCarburant);
        System.out.println("Rechargeable : " + rechargeable);
        System.out.println("Réservoir : " + reservoir + " %");
        System.out.println("Niveau : " + niveau + " %");
        System.out.println("Type : " + type);
        System.out.println("WAP : " + wap);
        System.out.println("Consommation : " + consommation + " % par heure");
    }

    public void definirAttributs(Scanner sc) {
        int choix;
        do {
            System.out.println("1 marque | 2 carburant | 3 niveau | 4 capacité | 5 rechargeable");
            System.out.println("6 type | 7 wap | 8 consommation | 0 retour");
            choix = Saisie.entier(sc, "Choix : ");
            switch (choix) {
                case 1 -> marque = Saisie.texte(sc, "Marque : ");
                case 2 -> typeCarburant = Saisie.texte(sc, "Type de batterie : ");
                case 3 -> niveau = Saisie.reel(sc, "Niveau (%) : ");
                case 4 -> reservoir = Saisie.reel(sc, "Capacité (%) : ");
                case 5 -> rechargeable = Saisie.oui(sc, "Rechargeable");
                case 6 -> type = Saisie.texte(sc, "Type (GSM, AMPS, NTM) : ");
                case 7 -> wap = Saisie.oui(sc, "Services WAP");
                case 8 -> consommation = Saisie.reel(sc, "Consommation (% par heure) : ");
                default -> {
                }
            }
        } while (choix != 0);
    }
}
