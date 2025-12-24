public class mainPanier {
    public static void main(String[] args) {
        Article a1 = new Article("Livre", 15.50);
        Article a2 = new Article("Stylo", 2.00);
        Article a3 = new Article("Cahier", 5.25);

        Panier monPanier = new Panier();

        monPanier.ajouterArticle(a1);
        monPanier.ajouterArticle(a2);
        monPanier.ajouterArticle(a3);

        monPanier.afficherPanier();
        System.out.println("Total : " + monPanier.calculerTotal() + " €");
    }
}
