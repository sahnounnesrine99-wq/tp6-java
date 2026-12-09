package techstore;
public class Smartphone extends Article {
    private int stockageGo;
    public Smartphone(String ref, String nom, double prix, int stockageGo) { super(ref, nom, prix); this.stockageGo = stockageGo; }
    public int getStockageGo() { return stockageGo; }
    @Override public String toString() { return super.toString() + " | " + stockageGo + " Go"; }
}
