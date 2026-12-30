package banque.repository;

import banque.entities.Compte;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {

    List<Compte> findByTitulaireContainingIgnoreCase(String motCle);
}
