package fr.lns.agripartage.agriculteur;

/** RG3 : un agriculteur est créé directement dans son exploitation (identifiée par son SIRET). */
public record CreerAgriculteurRequest(
        String nom,
        String prenom,
        String telephoneMobile,
        String email,
        String siretExploitation) {
}