package banque.repository;

import banque.entities.Operation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    List<Operation> findByCompteIdOrderByIdAsc(Long compteId);

    void deleteByCompteId(Long compteId);
}
