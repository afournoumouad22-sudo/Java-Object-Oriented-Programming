package banque.repository;

import banque.entities.CompteBancaire;

import java.util.List;
import java.util.Optional;

public interface CompteRepository {
    void save(CompteBancaire c);
    Optional<CompteBancaire> findById(int id);
    List<CompteBancaire> findAll();
}
