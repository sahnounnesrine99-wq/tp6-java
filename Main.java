package techstore;
import java.util.*;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static String lire(String m) { System.out.print(m); return sc.nextLine().trim(); }
    static int lireInt(String m) { while (true) try { return Integer.parseInt(lire(m)); } catch (NumberFormatException e) { System.out.println("Entier attendu."); } }
    static double lireDouble(String m) { while (true) try { return Double.parseDouble(lire(m)); } catch (NumberFormatException e) { System.out.println("Nombre attendu."); } }

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur("Ben Ali", "Sami", stock);
        Client client = new Client("Trabelsi", "Amel");
        gerant.ajouterArticle("PC1", "Laptop Pro", 2500, 16, 5);
        gerant.ajouterArticle("PH1", "Phone X", 1200, 128, 10, true);

        int choix;
        do {
            choix = lireInt("\n0 : Gérant, 1 : Client, 2 : Quitter\n> ");
            if (choix == 0) menuGerant(gerant);
            else if (choix == 1) menuClient(client, stock);
        } while (choix != 2);
    }

    static void menuGerant(Administrateur g) {
        int c;
        do {
            c = lireInt("\n[Gérant] 0:Ajouter ordinateur 1:Ajouter smartphone 2:Modifier 3:Supprimer 4:Afficher stock 5:Quitter\n> ");
            switch (c) {
                case 0 -> g.ajouterArticle(lire("Réf : "), lire("Nom : "), lireDouble("Prix : "), lireInt("RAM (Go) : "), lireInt("Quantité : "));
                case 1 -> g.ajouterArticle(lire("Réf : "), lire("Nom : "), lireDouble("Prix : "), lireInt("Stockage (Go) : "), lireInt("Quantité : "), true);
                case 2 -> System.out.println(g.modifierArticle(lire("Réf : "), lire("Nouveau nom : "), lireDouble("Nouveau prix : "), lireInt("Nouvelle quantité : ")) ? "Modifié." : "Référence introuvable.");
                case 3 -> System.out.println(g.supprimerArticle(lire("Réf : ")) ? "Supprimé." : "Référence introuvable.");
                case 4 -> g.afficherStock();
            }
        } while (c != 5);
    }

    static void menuClient(Client cl, Stock stock) {
        System.out.println("Bonjour cher/chère client(e)");
        int c;
        do {
            c = lireInt("\n[Client] 0:Ajouter au panier 1:Consulter panier 2:Consulter stock 3:Mettre à jour quantité 4:Supprimer du panier 5:Finaliser 6:Annuler 7:Quitter\n> ");
            switch (c) {
                case 0 -> System.out.println(cl.ajouterAuPanier(stock, lire("Réf : "), lireInt("Quantité : ")) ? "Ajouté." : "Impossible (référence ou quantité invalide).");
                case 1 -> cl.afficherMonPanier();
                case 2 -> { if (lireInt("1:Prix croissant 2:Prix décroissant > ") == 2) cl.afficherStockDecroissant(stock); else cl.afficherStockCroissant(stock); }
                case 3 -> System.out.println(cl.mettreAjourQuantite(stock, lire("Réf : "), lireInt("Nouvelle quantité : ")) ? "Mis à jour." : "Impossible.");
                case 4 -> System.out.println(cl.supprimerArticle(lire("Réf : ")) ? "Supprimé." : "Référence introuvable.");
                case 5 -> cl.finaliserCommande(stock);
                case 6 -> { cl.annulerCommande(); System.out.println("Commande annulée."); }
            }
        } while (c != 7);
    }
}
