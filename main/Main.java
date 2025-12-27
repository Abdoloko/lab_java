package interpka.main;

import interpka.classes.Electroménagers;
import interpka.classes.Magasin;
import interpka.classes.Primeurs;

public class Main {
    public static void main(String[] args) {
        // a. Instanciation du magasin

        Electroménagers[] rayonsElectro = new Electroménagers[10];
        Primeurs[] rayonsPrimeurs = new Primeurs[10];
        Magasin monMagasin = new Magasin("Fournisseur Central", "SuperMarché Marrakech", rayonsElectro, rayonsPrimeurs, 0, 5000);

        // b. Ajout d'articles
        Electroménagers tv = new Electroménagers(1, 2000, 3000, "TV LED Sony", "Sony Corp", 0);
        Primeurs pommes = new Primeurs(2, 5, 12, "Pommes Gala", "Vergers Atlas", 0);

        monMagasin.getProd_art_tro()[0] = tv;
        monMagasin.getProd_art_pre()[0] = pommes;

        // c. Remplissage des stocks
        System.out.println("--- Remplissage des stocks ---");
        tv.remplirStock(10); // 10 TV
        pommes.remplirStock(50); // 50 kg de pommes

      
        System.out.println("--- Simulation des ventes ---");
        
        // Vente d'une TV
        double revenuTV = tv.vendre(2);
        monMagasin.setRevenus(monMagasin.getRevenus() + revenuTV);
        System.out.println("Vente de 2 TV pour : " + revenuTV + " DH");

        // Vente 
        double revenuPommes = pommes.vendre(10.5);
        monMagasin.setRevenus(monMagasin.getRevenus() + revenuPommes);
        System.out.println("Vente de 10.5 kg de pommes pour : " + revenuPommes + " DH");

        // Affichage 
        System.out.println("\n--- État final du magasin ---");
        monMagasin.description();
        System.out.println("Taux de rendement du magasin : " +  monMagasin.calctauxRend()*100 + " %");
    }
}