public class Panier {
    private final Article[] articles;
    private int nombreArticles;

    public Panier() {
        this.articles = new Article[5];
        this.nombreArticles = 0;
    }

    public void ajouterArticle(Article article) {
        if (nombreArticles < articles.length) {
            articles[nombreArticles] = article;
            nombreArticles++;
        }
    }

    public double calculerTotal() {
        double total = 0;
        for (int i = 0; i < nombreArticles; i++) {
            total += articles[i].getPrix();
        }
        return total;
    }

    public void afficherPanier() {
        for (int i = 0; i < nombreArticles; i++) {
            System.out.println(articles[i].toString());
        }
    }


}