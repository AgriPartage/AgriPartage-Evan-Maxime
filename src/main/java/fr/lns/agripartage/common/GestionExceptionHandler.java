package fr.lns.agripartage.common;

import java.util.NoSuchElementException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Traduit les exceptions métier en réponses HTTP, pour toutes les features. */
@RestControllerAdvice
public class GestionExceptionHandler {

    /** Donnée invalide (Controles, règles de gestion sur les valeurs) : 400. */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail donneeInvalide(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    /** Ressource absente : 404. */
    @ExceptionHandler(NoSuchElementException.class)
    public ProblemDetail introuvable(NoSuchElementException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    /** Action incompatible avec l'état courant (doublon, déjà rattaché...) : 409. */
    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail etatIncompatible(IllegalStateException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    /** Filet de sécurité : une contrainte de la base (unicité, clé étrangère) a été violée : 409. */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail contrainteBase(DataIntegrityViolationException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "L'opération viole une contrainte d'intégrité des données");
    }
}