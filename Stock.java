package techstore;
import java.util.*;
public class Stock {
    private ArrayList<Element> articleList = new ArrayList<>();
    public int getArticleNb() { return articleList.size(); }
    public ArrayList<Element> getArticleList() { return articleList; }

    public Element trouver(String ref) {
        for (Element e : articleList) if (e.getReferenceArticle().equals(ref)) return e;
        return null;
    }
    public void ajouter(Article a, int qte) {
        Element e = trouver(a.getReference());
        if (e != null) e.setQuantite(e.getQuantite() + qte);
        else articleList.add(new Element(a, qte));
    }
    public boolean supprimer(String ref) {
        Element e = trouver(ref);
        return e != null && articleList.remove(e);
    }
    public String toString(Element[] articleTable) {
        String d = "";
        for (int i = 0; i < articleTable.length; i++) d += articleTable[i].toString() + "\n";
        return d;
    }
    @Override public String toString() { return toString(articleList.toArray(new Element[0])); }

    public Element[] filtrerPrix() {
        Element[] t = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) t[i] = articleList.get(i);
        Arrays.sort(t, new SortbyPrice());
        return t;
    }
    public void afficherCroissant() { System.out.println(toString(filtrerPrix())); }
    public void afficherDecroissant() {
        Element[] t = filtrerPrix();
        Arrays.sort(t, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(t));
    }
}
