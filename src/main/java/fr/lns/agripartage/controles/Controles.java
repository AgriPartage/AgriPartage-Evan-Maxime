package fr.lns.agripartage.controles;

/**
 * Contrôles réutilisables par les entités du modèle.
 * Chaque violation lève une IllegalArgumentException avec un message clair.
 */
public final class Controles {

    private Controles() {
        // classe utilitaire : pas d'instance
    }

    public static <T> T exigerNonNul(T valeur, String champ) {
        if (valeur == null) {
            throw new IllegalArgumentException(champ + " est obligatoire");
        }
        return valeur;
    }

    /** Exige un texte non vide et le renvoie sans espaces superflus. */
    public static String exigerTexte(String valeur, String champ) {
        String texte = exigerNonNul(valeur, champ).strip();
        if (texte.isEmpty()) {
            throw new IllegalArgumentException(champ + " ne peut pas être vide");
        }
        return texte;
    }

    /** Exige un texte respectant une expression régulière (après suppression des espaces). */
    public static String exigerFormat(String valeur, String regex, String champ, String exemple) {
        String texte = exigerNonNul(valeur, champ).replace(" ", "");
        if (!texte.matches(regex)) {
            throw new IllegalArgumentException(champ + " invalide : « " + valeur + " » (attendu : " + exemple + ")");
        }
        return texte;
    }

    public static int exigerStrictementPositif(int valeur, String champ) {
        if (valeur <= 0) {
            throw new IllegalArgumentException(champ + " doit être strictement positif (reçu : " + valeur + ")");
        }
        return valeur;
    }
}