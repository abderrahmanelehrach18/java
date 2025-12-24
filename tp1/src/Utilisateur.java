public class Utilisateur {
    private final String nom;
    private static int compteurUtilisateurs = 0;

    public Utilisateur(String nom) {
        this.nom = nom;
        compteurUtilisateurs++;
    }

    public static int getCompteurUtilisateurs() {
        return compteurUtilisateurs;
    }


}