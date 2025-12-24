public class Article {
    private final String nom;
    private final double prix;

    public Article(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public double getPrix() { return prix; }


    public String toString() {
        return nom + " - " + prix;
    }
}