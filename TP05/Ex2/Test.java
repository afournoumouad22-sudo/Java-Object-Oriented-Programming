package TP05.Ex2;

import java.io.*;
import java.util.Scanner;

public class Test {
    static Voiture voiture = new Voiture();
    static Portable portable = new Portable();
    static Scanner sc = new Scanner(System.in);
    static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static int lireInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Entrez un entier valide.");
            }
        }
    }

    static double lireDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre valide.");
            }
        }
    }

    static GestionCarburant choisirMachine() {
        int m;
        do {
            m = lireInt("Machine (1 = voiture, 2 = portable) : ");
        } while (m != 1 && m != 2);
        return (m == 1) ? voiture : portable;
    }

    static void save() {
        String chemin = lireTexte("Chemin du fichier : ");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(chemin))) {
            out.writeObject(voiture);
            out.writeObject(portable);
            System.out.println("Données enregistrées.");
        } catch (IOException e) {
            System.out.println("Erreur d'écriture : " + e.getMessage());
        }
    }

    static void load() {
        String chemin = lireTexte("Chemin du fichier : ");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(chemin))) {
            voiture = (Voiture) in.readObject();
            portable = (Portable) in.readObject();
            System.out.println("Données chargées.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur de lecture : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int choix;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Définir la voiture");
            System.out.println("2. Définir le portable");
            System.out.println("3. Afficher les attributs");
            System.out.println("4. Remplir");
            System.out.println("5. Consommer");
            System.out.println("6. Jauger");
            System.out.println("7. Plein");
            System.out.println("8. Save()");
            System.out.println("9. Load()");
            System.out.println("10. Quitter");

            choix = lireInt("Votre choix : ");

            switch (choix) {
                case 1:
                    voiture.definirAttributs();
                    break;

                case 2:
                    portable.definirAttributs();
                    break;

                case 3:
                    voiture.afficherAttributs();
                    portable.afficherAttributs();
                    break;

                case 4:
                    GestionCarburant m4 = choisirMachine();
                    double q = lireDouble("Quantité à ajouter : ");
                    double ajoute = m4.remplir(q);
                    System.out.println("Quantité réellement ajoutée : " + ajoute);
                    break;

                case 5:
                    GestionCarburant m5 = choisirMachine();
                    m5.consommer();
                    System.out.println("Nouveau niveau : " + m5.jauge());
                    break;

                case 6:
                    System.out.println("Voiture  : " + voiture.jauge() + " L");
                    System.out.println("Portable : " + portable.jauge() + " %");
                    break;

                case 7:
                    GestionCarburant m7 = choisirMachine();
                    m7.plein();
                    System.out.println("Niveau : " + m7.jauge());
                    break;

                case 8:
                    save();
                    break;

                case 9:
                    load();
                    break;

                case 10:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 10);

        sc.close();
    }
}
