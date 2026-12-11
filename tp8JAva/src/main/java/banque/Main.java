package banque;

import banque.dao.CompteDao;
import banque.dao.OperationDao;
import banque.dao.UserDao;
import banque.repository.CompteRepository;
import banque.repository.OperationRepository;
import banque.repository.UserRepository;
import banque.service.AuthService;
import banque.service.CompteService;

public class Main {

    public static void main(String[] args) {

        CompteRepository compteRepo = new CompteDao();
        OperationRepository operationRepo = new OperationDao();
        UserRepository userRepo = new UserDao();

        CompteService comptes = new CompteService(
            compteRepo,
            operationRepo
        );

        AuthService auth = new AuthService(userRepo);
        MenuConsole menu = new MenuConsole(auth, comptes);

        try {
            menu.demarrer();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}