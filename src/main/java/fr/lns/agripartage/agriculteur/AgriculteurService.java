package fr.lns.agripartage.agriculteur;

import fr.lns.agripartage.common.Controles;
import fr.lns.agripartage.exploitation.Exploitation;
import fr.lns.agripartage.exploitation.ExploitationRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cette feature dépend de l'exploitation par son repository seulement : ExploitationService
 * dépend lui de AgriculteurService, et deux services ne doivent pas se référencer mutuellement.
 */
@Service
@Transactional(readOnly = true)
public class AgriculteurService {

    private final AgriculteurRepository agriculteurRepository;
    private final ExploitationRepository exploitationRepository;

    public AgriculteurService(AgriculteurRepository agriculteurRepository,
                              ExploitationRepository exploitationRepository) {
        this.agriculteurRepository = agriculteurRepository;
        this.exploitationRepository = exploitationRepository;
    }

    /** RG3 : crée l'agriculteur et le rattache à son exploitation. */
    @Transactional
    public AgriculteurResponse creer(CreerAgriculteurRequest requete) {
        Controles.exigerNonNul(requete, "La requête");
        String siret = Controles.exigerNonNul(requete.siretExploitation(), "Le SIRET de l'exploitation")
                .replace(" ", "");
        Exploitation exploitation = exploitationRepository.findById(siret)
                .orElseThrow(() -> new NoSuchElementException("Exploitation introuvable : " + siret));

        Agriculteur agriculteur = nouvelAgriculteur(requete.nom(), requete.prenom(),
                requete.telephoneMobile(), requete.email());
        exploitation.ajouterMembre(agriculteur);
        // Enregistré en cascade ; saveAndFlush rend visible l'identifiant généré.
        exploitationRepository.saveAndFlush(exploitation);
        return AgriculteurResponse.from(agriculteur);
    }

    /**
     * Construit un agriculteur valide dont l'e-mail n'est pas déjà pris, sans l'enregistrer.
     * Utilisé aussi par ExploitationService pour créer le représentant d'une nouvelle exploitation.
     */
    public Agriculteur nouvelAgriculteur(String nom, String prenom, String telephoneMobile, String email) {
        Agriculteur agriculteur = new Agriculteur(nom, prenom, telephoneMobile, email);
        if (agriculteurRepository.existsByEmail(agriculteur.getEmail())) {
            throw new IllegalStateException(
                    "Un agriculteur est déjà enregistré avec l'adresse " + agriculteur.getEmail());
        }
        return agriculteur;
    }

    public List<AgriculteurResponse> lister() {
        return agriculteurRepository.findAll().stream().map(AgriculteurResponse::from).toList();
    }

    public List<AgriculteurResponse> listerParExploitation(String siret) {
        String numero = siret == null ? "" : siret.replace(" ", "");
        return agriculteurRepository.findByExploitationSiret(numero).stream()
                .map(AgriculteurResponse::from).toList();
    }

    public AgriculteurResponse trouver(Long id) {
        return AgriculteurResponse.from(agriculteurRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agriculteur introuvable : " + id)));
    }
}