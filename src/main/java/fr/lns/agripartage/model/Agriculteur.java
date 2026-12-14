package fr.lns.agripartage.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Personne qui vient chercher le matériel pour le compte d'une exploitation.
 * RG : une personne ne travaille que pour une seule exploitation.
 */
@Entity
@Table(name = "agriculteur")
public class Agriculteur {

    private static final String REGEX_TELEPHONE = "0[67][0-9]{8}";
    private static final String REGEX_EMAIL = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nom;

    @Column(nullable = false, length = 80)
    private String prenom;

    @Column(name = "telephone_mobile", nullable = false, length = 10)
    private String telephoneMobile;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "siret_exploitation", nullable = false)
    private Exploitation exploitation;

    /** Constructeur réservé à JPA. */
    protected Agriculteur() {
    }

    /**
     * Constructeur métier. L'agriculteur est rattaché à son exploitation
     * ensuite, par {@link Exploitation#ajouterMembre(Agriculteur)}.
     */
    public Agriculteur(String nom, String prenom, String telephoneMobile, String email) {
        this.nom = Controles.exigerTexte(nom, "Le nom");
        this.prenom = Controles.exigerTexte(prenom, "Le prénom");
        this.telephoneMobile = Controles.exigerFormat(telephoneMobile, REGEX_TELEPHONE,
                "Le téléphone mobile", "10 chiffres commençant par 06 ou 07");
        this.email = Controles.exigerFormat(email, REGEX_EMAIL, "L'adresse e-mail", "prenom.nom@domaine.fr");
    }

    /** Appelée uniquement par Exploitation pour maintenir les deux côtés de l'association. */
    void rattacherA(Exploitation exploitation) {
        this.exploitation = Controles.exigerNonNul(exploitation, "L'exploitation");
    }

    public boolean estRepresentant() {
        return exploitation != null && exploitation.getRepresentant() == this;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getTelephoneMobile() {
        return telephoneMobile;
    }

    public String getEmail() {
        return email;
    }

    public Exploitation getExploitation() {
        return exploitation;
    }
}