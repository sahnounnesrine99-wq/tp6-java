package techstore;
public class Ordinateur extends Article {
    private int ramGo;
    public Ordinateur(String ref, String nom, double prix, int ramGo) { super(ref, nom, prix); this.ramGo = ramGo; }
    public int getRamGo() { return ramGo; }
    @Override public String toString() { return super.toString() + " | RAM " + ramGo + " Go"; }
}
