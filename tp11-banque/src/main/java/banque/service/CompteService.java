package banque.service;

import banque.entities.Compte;
import banque.entities.Operation;
import banque.entities.TypeOperation;
import banque.exceptions.CompteIntrouvableException;
import banque.exceptions.OperationRefuseeException;
import banque.repository.CompteRepository;
import banque.repository.OperationRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompteService {

    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;

    public CompteService(CompteRepository compteRepository, OperationRepository operationRepository) {
        this.compteRepository = compteRepository;
        this.operationRepository = operationRepository;
    }

    public List<Compte> lister() {
        return compteRepository.findAll();
    }

    public Compte consulter(Long id) {
        return compteRepository.findById(id).orElseThrow(() -> new CompteIntrouvableException(id));
    }

    public List<Compte> rechercher(String motCle) {
        return compteRepository.findByTitulaireContainingIgnoreCase(motCle);
    }

    public Compte creer(Compte compte) {
        if (compte.getSolde() < 0) {
            throw new OperationRefuseeException("Création refusée : solde initial négatif.");
        }
        return compteRepository.save(compte);
    }

    public Compte modifier(Long id, Compte donnees) {
        Compte compte = consulter(id);
        compte.setTitulaire(donnees.getTitulaire());
        return compteRepository.save(compte);
    }

    @Transactional
    public void supprimer(Long id) {
        Compte compte = consulter(id);
        operationRepository.deleteByCompteId(id);
        compteRepository.delete(compte);
    }

    @Transactional
    public Compte deposer(Long id, double montant) {
        return crediter(id, montant, TypeOperation.DEPOT);
    }

    @Transactional
    public Compte retirer(Long id, double montant) {
        return debiter(id, montant, TypeOperation.RETRAIT);
    }

    @Transactional
    public void virement(Long source, Long destination, double montant) {
        debiter(source, montant, TypeOperation.VIREMENT_EMIS);
        crediter(destination, montant, TypeOperation.VIREMENT_RECU);
    }

    @Transactional(readOnly = true)
    public List<Operation> historique(Long id) {
        consulter(id);
        return operationRepository.findByCompteIdOrderByIdAsc(id);
    }

    private Compte debiter(Long id, double montant, TypeOperation type) {
        if (montant <= 0) {
            throw new OperationRefuseeException("Retrait refusé : montant invalide.");
        }
        Compte compte = consulter(id);
        if (montant > compte.getSolde()) {
            throw new OperationRefuseeException("Retrait refusé : solde insuffisant pour " + compte.getTitulaire() + ".");
        }
        compte.setSolde(compte.getSolde() - montant);
        compteRepository.save(compte);
        operationRepository.save(new Operation(type, montant, compte));
        return compte;
    }

    private Compte crediter(Long id, double montant, TypeOperation type) {
        if (montant <= 0) {
            throw new OperationRefuseeException("Dépôt refusé : montant invalide.");
        }
        Compte compte = consulter(id);
        compte.setSolde(compte.getSolde() + montant);
        compteRepository.save(compte);
        operationRepository.save(new Operation(type, montant, compte));
        return compte;
    }
}
