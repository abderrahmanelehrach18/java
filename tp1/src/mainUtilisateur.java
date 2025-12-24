public class mainUtilisateur {
    public static void main(String[] args) {
        Utilisateur u1 = new Utilisateur("amina");
        Utilisateur u2 = new Utilisateur("mohammed");
        Utilisateur u3 = new Utilisateur("abderrahmane");
        Utilisateur u4 = new Utilisateur("saad");

        System.out.println("Nombre total d'utilisateurs créés : " + Utilisateur.getCompteurUtilisateurs());
    }
}
