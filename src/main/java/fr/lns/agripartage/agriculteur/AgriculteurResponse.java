package fr.lns.agripartage.agriculteur;

public record AgriculteurResponse(
        Long id,
        String nom,
        String prenom,
        String telephoneMobile,
        String email,
        String siretExploitation,
        boolean representant) {

    /** À appeler dans la transaction du service (l'exploitation est chargée paresseusement). */
    public static AgriculteurResponse from(Agriculteur a) {
        return new AgriculteurResponse(a.getId(), a.getNom(), a.getPrenom(), a.getTelephoneMobile(),
                a.getEmail(), a.getExploitation().getSiret(), a.estRepresentant());
    }
}