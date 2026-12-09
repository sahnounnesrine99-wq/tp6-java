package techstore;
import java.util.Comparator;
public class SortbyPrice implements Comparator<Element> {
    // Le code fourni (Math.ceil de la différence) considère à tort égaux deux prix
    // dont l'écart est < 1 en valeur négative ; Double.compare est exact.
    @Override public int compare(Element a, Element b) {
        return Double.compare(a.getPrixArticle(), b.getPrixArticle());
    }
}
