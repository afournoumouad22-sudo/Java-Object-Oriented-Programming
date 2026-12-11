package banque.service;

import banque.config.ConnexionBD;
import banque.entities.CompteBancaire;
import banque.entities.Operation;
import banque.entities.TypeOperation;
import banque.exceptions.OperationRefuseeException;
import banque.repository.CompteRepository;
import banque.repository.OperationRepository;

import java.util.List;

public class CompteService {
    private final CompteRepository comptes;
    private final OperationRepository operations;

    public CompteService(CompteRepository comptes, OperationRepository operations) {
        this.comptes = comptes;
        this.operations = operations;
    }

    public CompteBancaire ouvrirCompte(String titulaire, double soldeInitial) {
        if (soldeInitial < 0)
            throw new OperationRefuseeException("Ouverture refusée : solde initial négatif.");

        CompteBancaire[] resultat = new CompteBancaire[1];

        ConnexionBD.commit(() -> {
            CompteBancaire c = new CompteBancaire(null, titulaire, 0);
            comptes.save(c);                      
            if (soldeInitial > 0) {
                c.deposer(soldeInitial);
                comptes.save(c);                 
                operations.save(new Operation(c.getId(), TypeOperation.DEPOT, soldeInitial));
            }
            resultat[0] = c;
        });
        return resultat[0];
    }

    public CompteBancaire consulter(int id) {
        return comptes.findById(id)
                .orElseThrow(() -> new OperationRefuseeException("Compte introuvable : " + id));
    }

    public List<CompteBancaire> listerComptes() {
        return comptes.findAll();
    }

    public void deposer(int id, double montant) {
        ConnexionBD.commit(() -> {
            CompteBancaire c = consulter(id);
            c.deposer(montant);
            comptes.save(c);
            operations.save(new Operation(id, TypeOperation.DEPOT, montant));
        });
    }

    public void retirer(int id, double montant) {
        ConnexionBD.commit(() -> {
            CompteBancaire c = consulter(id);
            c.retirer(montant);
            comptes.save(c);
            operations.save(new Operation(id, TypeOperation.RETRAIT, montant));
        });
    }

    public void virement(int idSrc, int idDest, double montant) {
        ConnexionBD.commit(() -> {
            CompteBancaire src = consulter(idSrc);
            src.retirer(montant);
            comptes.save(src);
            operations.save(new Operation(idSrc, TypeOperation.VIREMENT_EMIS, montant));

            CompteBancaire dest = consulter(idDest);
            dest.deposer(montant);
            comptes.save(dest);
            operations.save(new Operation(idDest, TypeOperation.VIREMENT_RECU, montant));
        });
    }

    public List<Operation> historique(int id) {
        consulter(id);                            
        return operations.findByCompte(id);
    }
}
