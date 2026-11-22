package TP05.Ex2;

public class Portable extends Appareils {
    private String type;        
    private boolean wap;
    private double consommation;  

    public Portable() {
        super("", "batteries", 100, true);
        this.type = "GSM";
        this.wap = false;
        this.consommation = 0;
    }

    public Portable(String marque, String typeCarburant, double niveau,
                    boolean rechargeable, String type, boolean wap,
                    double consommation) {
        super(marque, typeCarburant, niveau, rechargeable);
        this.type = type;
        this.wap = wap;
        this.consommation = consommation;
    }

    @Override
    public void consommer() {
        niveau = Math.max(0, niveau - consommation);
    }

    public void afficherAttributs() {
        System.out.println("--- Portable ---");
        System.out.println("Marque         : " + marque);
        System.out.println("Carburant      : " + typeCarburant);
        System.out.println("Niveau         : " + niveau + " %");
        System.out.println("Rechargeable   : " + rechargeable);
        System.out.println("Type           : " + type);
        System.out.println("WAP            : " + wap);
        System.out.println("Consommation   : " + consommation + " %/heure");
    }

    public void definirAttributs() {
        int choix;
        do {
            System.out.println("\n--- Définir le portable ---");
            System.out.println("1. Marque");
            System.out.println("2. Type de carburant");
            System.out.println("3. Niveau");
            System.out.println("4. Type (GSM / AMPS / NTM)");
            System.out.println("5. WAP");
            System.out.println("6. Consommation");
            System.out.println("0. Retour");
            choix = Test.lireInt("Votre choix : ");

            switch (choix) {
                case 1: marque = Test.lireTexte("Marque : "); break;
                case 2:
                    String c;
                    do {
                        c = Test.lireTexte("Carburant (piles / piles rechargeables / batteries) : ");
                    } while (!c.equals("piles") && !c.equals("piles rechargeables")
                             && !c.equals("batteries"));
                    typeCarburant = c;
                    rechargeable = !c.equals("piles");
                    break;
                case 3:
                    niveau = Test.lireDouble("Niveau (%) : ");
                    if (niveau > 100) niveau = 100;
                    break;
                case 4:
                    String t;
                    do {
                        t = Test.lireTexte("Type (GSM / AMPS / NTM) : ").toUpperCase();
                    } while (!t.equals("GSM") && !t.equals("AMPS") && !t.equals("NTM"));
                    type = t;
                    break;
                case 5:
                    wap = Test.lireTexte("WAP (o/n) : ").equalsIgnoreCase("o");
                    break;
                case 6: consommation = Test.lireDouble("Consommation (%/heure) : "); break;
                case 0: break;
                default: System.out.println("Choix invalide !");
            }
        } while (choix != 0);
    }
}