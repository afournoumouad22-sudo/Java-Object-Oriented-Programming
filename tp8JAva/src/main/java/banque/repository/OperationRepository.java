package banque.repository;

import banque.entities.Operation;

import java.util.List;

public interface OperationRepository {
    void save(Operation o);
    List<Operation> findByCompte(int compteId);
}
