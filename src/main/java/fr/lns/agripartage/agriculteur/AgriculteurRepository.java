package fr.lns.agripartage.agriculteur;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgriculteurRepository extends JpaRepository<Agriculteur, Long> {

    boolean existsByEmail(String email);

    List<Agriculteur> findByExploitationSiret(String siret);
}