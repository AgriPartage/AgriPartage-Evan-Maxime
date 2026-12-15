package fr.lns.agripartage.agriculteur;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agriculteurs")
public class AgriculteurController {

    private final AgriculteurService agriculteurService;

    public AgriculteurController(AgriculteurService agriculteurService) {
        this.agriculteurService = agriculteurService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgriculteurResponse creer(@RequestBody CreerAgriculteurRequest requete) {
        return agriculteurService.creer(requete);
    }

    /** Sans paramètre : tous les agriculteurs ; avec ?siret=... : ceux d'une exploitation. */
    @GetMapping
    public List<AgriculteurResponse> lister(@RequestParam(required = false) String siret) {
        return siret == null ? agriculteurService.lister() : agriculteurService.listerParExploitation(siret);
    }

    @GetMapping("/{id}")
    public AgriculteurResponse trouver(@PathVariable Long id) {
        return agriculteurService.trouver(id);
    }
}