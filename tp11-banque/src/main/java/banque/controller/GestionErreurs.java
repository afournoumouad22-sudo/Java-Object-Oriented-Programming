package banque.controller;

import banque.exceptions.CompteIntrouvableException;
import banque.exceptions.OperationRefuseeException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(CompteIntrouvableException.class)
    public ResponseEntity<Map<String, String>> compteIntrouvable(CompteIntrouvableException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erreur", e.getMessage()));
    }

    @ExceptionHandler(OperationRefuseeException.class)
    public ResponseEntity<Map<String, String>> operationRefusee(OperationRefuseeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("erreur", e.getMessage()));
    }
}
