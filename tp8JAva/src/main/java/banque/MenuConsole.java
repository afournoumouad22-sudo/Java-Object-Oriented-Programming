
package banque;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.naming.AuthenticationException;

import banque.entities.CompteBancaire;
import banque.entities.Operation;
import banque.entities.Role;
import banque.service.AuthService;
import banque.service.CompteService;

public class MenuConsole {

    private AuthService auth;
    private CompteService comptes;

    private Scanner sc = new Scanner(System.in);

    public MenuConsole(AuthService auth, CompteService comptes) {
        this.auth = auth;
        this.comptes = comptes;
    }

    public void demarrer() throws AuthenticationException {

        System.out.print("Entrer l'email : ");
        String email = sc.nextLine();

        System.out.print("Entrer votre mot de passe : ");
        String pass = sc.nextLine();

        auth.login(email, pass);

        if (auth.getConnecte().estAdmin()) {
            mainAdmin();
        } else {
            mainUser();
        }
    }

    public void mainAdmin() throws AuthenticationException {

        int choix;

        do {
            System.out.println("\n===== MENU ADMIN =====");
            System.out.println("Bienvenue " + auth.getConnecte().getEmail() + " (ADMIN)");
            System.out.println("1. Ouvrir un compte");
            System.out.println("2. Deposer");
            System.out.println("3. Retirer");
            System.out.println("4. Virement");
            System.out.println("5. Lister les comptes");
            System.out.println("6. Historique d'un compte");
            System.out.println("7. Creer un utilisateur");
            System.out.println("0. Déconnexion");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.print("Entrer titulaire : ");
                    String titulaire = sc.nextLine();

                    System.out.print("Entrer le solde initial : ");
                    double solde = sc.nextDouble();
                    sc.nextLine();

                    comptes.ouvrirCompte(titulaire, solde);
                    break;

                case 2:
                    System.out.println("Deposer");
                    System.out.print("Entrer l'identifiant de compte :");
                    int id_depot = sc.nextInt();
                    System.out.print("Entrer le solde :");
                    double solde_depot = sc.nextDouble();
                    comptes.deposer(id_depot, solde_depot);
                    break;

                case 3:
                    System.out.println("Retirer");
                    System.out.print("Entrer l'identifiant de compte :");
                    int id_retirer = sc.nextInt();
                    System.out.print("Entrer le solde :");
                    double solde_retirer = sc.nextDouble();
                    comptes.retirer(id_retirer, solde_retirer);
                    break;

                case 4:
                    System.out.println("Virement");
                    System.out.print("Entrer l'identifiant de compte (destinataire):");
                    int id_dest = sc.nextInt();
                    System.out.print("Entrer l'identifiant de compte (emetteur):");
                    int id_emet = sc.nextInt();
                    System.out.print("Entrer le solde :");
                    double solde_virer = sc.nextDouble();
                    comptes.virement(id_emet, id_dest, solde_virer);
                    break;
                    
                case 5:
                    System.out.println("Lister les comptes");
                    for(CompteBancaire c : comptes.listerComptes()){
                        System.out.println(c);
                    }
                    break;

                case 6:
                    System.out.println("Historique d'un compte");
                    System.out.print("Entrer l'ID : ");
                    int id_history = sc.nextInt();
                    List<Operation> historique = comptes.historique(id_history);
                    for(Operation op : historique){
                        System.out.println(op);
                    }
                    break;

                case 7:
                    System.out.println("Créer un utilisateur");
                    System.out.print("Entrer l'email de l'utilisateur :");
                    String email = sc.nextLine();
                    System.out.println("Entrer le mot de passe :");
                    String pass = sc.nextLine();
                    System.out.println("Role (Admin) ou (User) :");
                    Role role = Role.valueOf(sc.nextLine());
                    auth.createUser(email, pass, role);
                    break;

                case 0:
                    auth.logout();
                    System.out.println("Déconnexion réussie.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    public void mainUser() throws AuthenticationException {

        int choix;

        do {
            System.out.println("\n===== MENU USER =====");
            System.out.println("Bievenue " + auth.getConnecte().getEmail()  + " (USER)");
            System.out.println("1. Lister les comptes");
            System.out.println("2. Historique des comptes");
            System.out.println("3. Déconnexion");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("Lister les comptes");
                    for(CompteBancaire c : comptes.listerComptes()){
                        System.out.println(c);
                    }
                    break;

                case 2:
                    System.out.println("Historique des comptes");
                    System.out.print("Entrer l'ID : ");
                    int id = sc.nextInt();
                    List<Operation> historique = comptes.historique(id);
                    for(Operation op : historique){
                        System.out.println(op);
                    }
                    break;

                case 3:
                    auth.logout();
                    System.out.println("Déconnexion réussie.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 3);
    }
}

