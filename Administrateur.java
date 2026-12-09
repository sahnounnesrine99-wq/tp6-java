package techstore;
public class Administrateur extends Personne {
    private Stock stock;
    public Administrateur(String nom, String prenom) { super(nom, prenom); this.stock = new Stock(); }
    public Administrateur(String nom, String prenom, Stock stock) { super(nom, prenom); this.stock = stock; }
    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    public void ajouterArticle(String ref, String nom, double prix, int ram, int qte) {
        stock.ajouter(new Ordinateur(ref, nom, prix, ram), qte);
    }
    public void ajouterArticle(String ref, String nom, double prix, int stockageGo, int qte, boolean smartphone) {
        stock.ajouter(new Smartphone(ref, nom, prix, stockageGo), qte);
    }
    public boolean modifierArticle(String ref, String nom, double prix, int qte) {
        Element e = stock.trouver(ref);
        if (e == null) return false;
        e.getArticle().setNom(nom);
        e.getArticle().setPrix(prix);
        e.setQuantite(qte);
        return true;
    }
    public boolean supprimerArticle(String ref) { return stock.supprimer(ref); }
    public void afficherStock() { System.out.println(stock); }
    @Override public String toString() { return "Administrateur : " + super.toString() + "\nStock :\n" + stock; }
}
