import java.util.Scanner;

public class Saisie {

    public static int entier(Scanner sc, String invite) {
        while (true) {
            System.out.print(invite);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valeur invalide.");
            }
        }
    }

    public static double reel(Scanner sc, String invite) {
        while (true) {
            System.out.print(invite);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Valeur invalide.");
            }
        }
    }

    public static String texte(Scanner sc, String invite) {
        System.out.print(invite);
        return sc.nextLine().trim();
    }

    public static boolean oui(Scanner sc, String invite) {
        return texte(sc, invite + " (o/n) : ").equalsIgnoreCase("o");
    }
}
