package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class App {
    public static void main(String[] args) throws Exception {

        CategorieService cs   = new CategorieService();
        ProduitService ps     = new ProduitService();
        CommandeService cmdS  = new CommandeService();
        LigneCommandeService ls = new LigneCommandeService();

        // ── 1. Insert test data ──────────────────────────────────────────

        Categorie cat = new Categorie("INFO", "Informatique");
        cs.create(cat);

        Produit p1 = new Produit(120.0f, cat, "ES12");
        Produit p2 = new Produit(100.0f, cat, "ZR85");
        Produit p3 = new Produit(200.0f, cat, "EE85");
        ps.create(p1);
        ps.create(p2);
        ps.create(p3);

        // Date: 14 Mars 2013
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date date = new Date(sdf.parse("14/03/2013").getTime());
        Commande cmd = new Commande(date);
        cmdS.create(cmd);

        ls.create(new LigneCommandeProduit(7,  p1, cmd));
        ls.create(new LigneCommandeProduit(14, p2, cmd));
        ls.create(new LigneCommandeProduit(5,  p3, cmd));

        // ── 2. Display the result ────────────────────────────────────────

        afficherCommande(cmdS, ps, 1);  // pass the commande id
        printAllCommandes(cmdS);
    }
    public static void printAllCommandes(CommandeService cmdS) {
        List<Commande> commandes = cmdS.findAll();

        if (commandes == null || commandes.isEmpty()) {
            System.out.println("No commands found.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);

        System.out.println("\n=== LIST OF ALL COMMANDS ===");
        for (Commande cmd : commandes) {
            String dateStr = sdf.format(cmd.getDate());
            System.out.println("ID: " + cmd.getId() + "\tDate: " + dateStr);
        }
    }
    static void afficherCommande(CommandeService cmdS, ProduitService ps, int id) {
        Commande cmd = cmdS.findById(id);

        // Add null check
        if (cmd == null) {
            System.out.println("No command found with ID: " + id);
            return;  // Exit early
        }

        // Rest of your code...
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
        String dateStr = sdf.format(cmd.getDate());

        System.out.println("Commande : " + cmd.getId() + "\tDate : " + dateStr);
        System.out.println("Liste des produits :");
        System.out.printf("%-15s %-12s %-10s%n", "Référence", "Prix", "Quantité");

        List<Object[]> lignes = ps.getProduitsParCommande(cmd);
        for (Object[] row : lignes) {
            String ref      = (String) row[0];
            float  prix     = (float)  row[1];
            int    quantite = (int)    row[2];
            System.out.printf("%-15s %-12s %-10d%n",
                    ref,
                    (int) prix + " DH",
                    quantite);
        }
    }
}