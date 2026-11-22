package TP05.Ex2;

public class Voiture extends Vehicules {
    private int passagers;
    private double typeMoteur;
    private String numeroMoteur;
    private String chassis;
    private String couleur;

    public Voiture() {
        super("", "essence", 50, 0, 0, 0);
        this.passagers = 0;
        this.typeMoteur = 0;
        this.numeroMoteur = "";
        this.chassis = "";
        this.couleur = "";
    }

    public Voiture(String marque, double reservoir, double niveau, double prix,
                   double consommation, int passagers, double typeMoteur,
                   String numeroMoteur, String chassis, String couleur) {
        super(marque, "essence", reservoir, niveau, prix, consommation);
        this.passagers = passagers;
        this.typeMoteur = typeMoteur;
        this.numeroMoteur = numeroMoteur;
        this.chassis = chassis;
        this.couleur = couleur;
    }

    public void afficherAttributs() {
        System.out.println("--- Voiture ---");
        System.out.println("Marque         : " + marque);
        System.out.println("Carburant      : " + typeCarburant);
        System.out.println("Réservoir      : " + reservoir + " L");
        System.out.println("Niveau         : " + niveau + " L");
        System.out.println("Prix           : " + prix);
        System.out.println("Consommation   : " + consommation + " L/100km");
        System.out.println("Passagers      : " + passagers);
        System.out.println("Cylindrée      : " + typeMoteur);
        System.out.println("N° moteur      : " + numeroMoteur);
        System.out.println("Châssis        : " + chassis);
        System.out.println("Couleur        : " + couleur);
    }

    public void definirAttributs() {
        int choix;
        do {
            System.out.println("\n--- Définir la voiture ---");
            System.out.println("1. Marque");
            System.out.println("2. Réservoir");
            System.out.println("3. Niveau");
            System.out.println("4. Prix");
            System.out.println("5. Consommation");
            System.out.println("6. Passagers");
            System.out.println("7. Cylindrée du moteur");
            System.out.println("8. Numéro du moteur");
            System.out.println("9. Châssis");
            System.out.println("10. Couleur");
            System.out.println("0. Retour");
            choix = Test.lireInt("Votre choix : ");

            switch (choix) {
                case 1: marque = Test.lireTexte("Marque : "); break;
                case 2: reservoir = Test.lireDouble("Réservoir (L) : "); break;
                case 3:
                    niveau = Test.lireDouble("Niveau (L) : ");
                    if (niveau > reservoir) niveau = reservoir;
                    break;
                case 4: prix = Test.lireDouble("Prix : "); break;
                case 5: consommation = Test.lireDouble("Consommation (L/100km) : "); break;
                case 6: passagers = Test.lireInt("Passagers : "); break;
                case 7: typeMoteur = Test.lireDouble("Cylindrée : "); break;
                case 8: numeroMoteur = Test.lireTexte("Numéro moteur : "); break;
                case 9: chassis = Test.lireTexte("Châssis : "); break;
                case 10: couleur = Test.lireTexte("Couleur : "); break;
                case 0: break;
                default: System.out.println("Choix invalide !");
            }
        } while (choix != 0);
    }
}