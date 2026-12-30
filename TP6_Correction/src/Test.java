import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Test {
    private static final Scanner sc = new Scanner(System.in);
    private static Voiture voiture = new Voiture();
    private static Portable portable = new Portable();

    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = Saisie.entier(sc, "Votre choix : ");
            switch (choix) {
                case 1 -> definir();
                case 2 -> {
                    GestionCarburant m = choisirMachine();
                    double ajoute = m.remplir(Saisie.reel(sc, "Quantité à ajouter : "));
                    System.out.println("Quantité ajoutée : " + ajoute);
                }
                case 3 -> choisirMachine().consommer();
                case 4 -> System.out.println("Niveau : " + choisirMachine().jauge());
                case 5 -> choisirMachine().plein();
                case 6 -> afficher();
                case 7 -> sauvegarder();
                case 8 -> charger();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private static void afficherMenu() {
        System.out.println("\n1 définir attributs | 2 remplir | 3 consommer | 4 jauge | 5 plein");
        System.out.println("6 afficher attributs | 7 save | 8 load | 0 quitter");
    }

    private static GestionCarburant choisirMachine() {
        int m = Saisie.entier(sc, "Machine (1 voiture, 2 portable) : ");
        return m == 1 ? voiture : portable;
    }

    private static void definir() {
        if (choisirMachine() == voiture) {
            voiture.definirAttributs(sc);
        } else {
            portable.definirAttributs(sc);
        }
    }

    private static void afficher() {
        if (choisirMachine() == voiture) {
            voiture.afficherAttributs();
        } else {
            portable.afficherAttributs();
        }
    }

    private static void sauvegarder() {
        String chemin = Saisie.texte(sc, "Chemin du fichier : ");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(chemin))) {
            oos.writeObject(voiture);
            oos.writeObject(portable);
            System.out.println("Données enregistrées.");
        } catch (IOException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void charger() {
        String chemin = Saisie.texte(sc, "Chemin du fichier : ");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(chemin))) {
            voiture = (Voiture) ois.readObject();
            portable = (Portable) ois.readObject();
            System.out.println("Données chargées.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
