package banque.controller;

import banque.entities.Compte;
import banque.entities.Operation;
import banque.service.CompteService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {

    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping
    public List<Compte> lister() {
        return compteService.lister();
    }

    @GetMapping("/{id}")
    public Compte consulter(@PathVariable Long id) {
        return compteService.consulter(id);
    }

    @GetMapping("/recherche")
    public List<Compte> rechercher(@RequestParam String motCle) {
        return compteService.rechercher(motCle);
    }

    @PostMapping
    public ResponseEntity<Compte> creer(@RequestBody Compte compte) {
        return ResponseEntity.status(HttpStatus.CREATED).body(compteService.creer(compte));
    }

    @PutMapping("/{id}")
    public Compte modifier(@PathVariable Long id, @RequestBody Compte donnees) {
        return compteService.modifier(id, donnees);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        compteService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/depot")
    public Compte deposer(@PathVariable Long id, @RequestBody MontantDTO dto) {
        return compteService.deposer(id, dto.montant());
    }

    @PostMapping("/{id}/retrait")
    public Compte retirer(@PathVariable Long id, @RequestBody MontantDTO dto) {
        return compteService.retirer(id, dto.montant());
    }

    @PostMapping("/virement")
    public ResponseEntity<Void> virement(@RequestBody VirementDTO dto) {
        compteService.virement(dto.source(), dto.destination(), dto.montant());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/operations")
    public List<Operation> historique(@PathVariable Long id) {
        return compteService.historique(id);
    }
}
