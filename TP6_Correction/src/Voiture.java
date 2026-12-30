import java.util.Scanner;

public class Voiture extends Vehicules {
    private static final long serialVersionUID = 1L;

    private int passagers;
    private String typeMoteur = "";
    private String numeroMoteur = "";
    private String chassis = "";
    private String couleur = "";

    public Voiture() {
        typeCarburant = "essence";
    }

    public void afficherAttributs() {
        System.out.println("Marque : " + marque);
        System.out.println("Carburant : " + typeCarburant);
        System.out.println("Réservoir : " + reservoir + " L");
        System.out.println("Niveau : " + niveau + " L");
        System.out.println("Prix : " + prix);
        System.out.println("Consommation : " + consommation + " L/100 km");
        System.out.println("Passagers : " + passagers);
        System.out.println("Type moteur : " + typeMoteur);
        System.out.println("Numéro moteur : " + numeroMoteur);
        System.out.println("Châssis : " + chassis);
        System.out.println("Couleur : " + couleur);
    }

    public void definirAttributs(Scanner sc) {
        int choix;
        do {
            System.out.println("1 marque | 2 réservoir | 3 niveau | 4 prix | 5 consommation");
            System.out.println("6 passagers | 7 type moteur | 8 numéro moteur | 9 châssis | 10 couleur | 0 retour");
            choix = Saisie.entier(sc, "Choix : ");
            switch (choix) {
                case 1 -> marque = Saisie.texte(sc, "Marque : ");
                case 2 -> reservoir = Saisie.reel(sc, "Réservoir (L) : ");
                case 3 -> niveau = Saisie.reel(sc, "Niveau (L) : ");
                case 4 -> prix = Saisie.reel(sc, "Prix : ");
                case 5 -> consommation = Saisie.reel(sc, "Consommation (L/100 km) : ");
                case 6 -> passagers = Saisie.entier(sc, "Passagers : ");
                case 7 -> typeMoteur = Saisie.texte(sc, "Type moteur : ");
                case 8 -> numeroMoteur = Saisie.texte(sc, "Numéro moteur : ");
                case 9 -> chassis = Saisie.texte(sc, "Châssis : ");
                case 10 -> couleur = Saisie.texte(sc, "Couleur : ");
                default -> {
                }
            }
        } while (choix != 0);
    }
}
