package techstore;
import java.io.*;
import java.util.*;
public class Client extends Personne {
    private static int idFacture = 0;
    private ArrayList<Element> panier;

    public Client(String nom, String prenom, ArrayList<Element> panier) { super(nom, prenom); this.panier = panier; }
    public Client(String nom, String prenom) { this(nom, prenom, new ArrayList<>()); }
    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String ref) {
        for (Element e : panier) if (e.getReferenceArticle().equals(ref)) return e;
        return null;
    }
    public boolean ajouterAuPanier(Stock stock, String ref, int qte) {
        Element enStock = stock.trouver(ref);
        if (enStock == null || qte <= 0) return false;
        Element dansPanier = trouverArticle(ref);
        int deja = dansPanier == null ? 0 : dansPanier.getQuantite();
        if (deja + qte > enStock.getQuantite()) return false;
        if (dansPanier != null) dansPanier.setQuantite(deja + qte);
        else panier.add(new Element(enStock.getArticle(), qte));
        return true;
    }
    public boolean mettreAjourQuantite(Stock stock, String ref, int qte) {
        Element e = trouverArticle(ref), s = stock.trouver(ref);
        if (e == null || s == null || qte <= 0 || qte > s.getQuantite()) return false;
        e.setQuantite(qte);
        return true;
    }
    public boolean supprimerArticle(String ref) {
        Element e = trouverArticle(ref);
        return e != null && panier.remove(e);
    }
    public void annulerCommande() { panier.clear(); }

    @Override public String toString() {
        String s = "Client : " + super.toString() + "\nPanier :\n";
        for (Element e : panier) s += e + "\n";
        return s;
    }
    public void afficherMonPanier() { System.out.println(this); }
    public void afficherStockCroissant(Stock s) { s.afficherCroissant(); }
    public void afficherStockDecroissant(Stock s) { s.afficherDecroissant(); }

    public double finaliserCommande(Stock stock) {
        if (panier.isEmpty()) { System.out.println("Panier vide."); return 0; }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " DT");
        for (Element e : panier) {
            Element s = stock.trouver(e.getReferenceArticle());
            if (s != null) {
                s.setQuantite(s.getQuantite() - e.getQuantite());
                if (s.getQuantite() <= 0) stock.supprimer(s.getReferenceArticle());
            }
        }
        panier.clear();
        return total;
    }

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String dir = "factures/";
        new File(dir).mkdirs();
        String file = dir + "Facture_" + System.currentTimeMillis() + "_" + idFacture + ".txt";
        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle() + "\t\t\t" + e.getQuantite() + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n\t\tTotal:\t" + total;
        try (BufferedWriter br = new BufferedWriter(new FileWriter(file))) {
            br.write(facture + "\n\n");
        } catch (IOException e) { e.printStackTrace(); }
        idFacture++;
        return total;
    }
}
